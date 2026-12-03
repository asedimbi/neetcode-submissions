class Twitter {

    private static class Tweet {
        final int tweetId;
        final int time;

        Tweet(int tweetId, int time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }

    private static class TweetEntry {
        final Tweet tweet;
        final int userId;
        final int index;

        TweetEntry(Tweet tweet, int userId, int index) {
            this.tweet = tweet;
            this.userId = userId;
            this.index = index;
        }
    }

    private final Map<Integer, Set<Integer>> followsMap =
        new HashMap<>();

    private final Map<Integer, List<Tweet>> tweetsMap =
        new HashMap<>();

    private int tweetTime = 0;

    public Twitter() {
    }

    public void postTweet(int userId, int tweetId) {
        tweetsMap.computeIfAbsent(userId, k -> new ArrayList<>())
                 .add(new Tweet(tweetId, tweetTime++));
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> feed = new ArrayList<>(10);

        PriorityQueue<TweetEntry> recentTweets =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(
                    b.tweet.time, a.tweet.time
                )
            );

        Set<Integer> followees = new HashSet<>(
            followsMap.getOrDefault(
                userId, Collections.emptySet()
            )
        );

        followees.add(userId);

        // Initialize heap with latest tweet from each user
        for (int followeeId : followees) {

            List<Tweet> tweets = tweetsMap.get(followeeId);

            if (tweets != null && !tweets.isEmpty()) {

                int index = tweets.size() - 1;

                recentTweets.offer(
                    new TweetEntry(
                        tweets.get(index), followeeId, index
                    )
                );
            }
        }

        // K-way merge
        while (feed.size() < 10 && !recentTweets.isEmpty()) {

            TweetEntry entry = recentTweets.poll();
            feed.add(entry.tweet.tweetId);

            int prevIndex = entry.index - 1;

            if (prevIndex >= 0) {

                Tweet previous =
                    tweetsMap.get(entry.userId).get(prevIndex);

                recentTweets.offer(
                    new TweetEntry(
                        previous, entry.userId, prevIndex
                    )
                );
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {

        followsMap.computeIfAbsent(
            followerId, k -> new HashSet<>()
        ).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        Set<Integer> followees = followsMap.get(followerId);

        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
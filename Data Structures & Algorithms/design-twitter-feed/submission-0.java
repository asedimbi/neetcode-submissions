class Twitter {

    class Tweet{
        int tweetId;
        int time;

        public Tweet(int tweetId, int time){
            this.tweetId = tweetId;
            this.time = time;
        }
    }
    
    class TweetEntry{
        int tweetId;
        int time;
        int userId;
        int userIndex;

        public TweetEntry(int tweetId, int time, int userId, int userIndex){
            this.tweetId = tweetId;
            this.time = time;
            this.userId = userId;
            this.userIndex = userIndex;
        }

    }

    private final Map<Integer, Set<Integer>> followsMap = new HashMap<>();
    private final Map<Integer, List<Tweet>> tweetsMap = new HashMap<>(); 
    private int tweetTime = 1;

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetsMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(
            new Tweet(tweetId, tweetTime++)
        );
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>(); // only tweetIds
        PriorityQueue<TweetEntry> recentTweets = new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time));

        //Add self if not already done
        followsMap.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);

        //Get all followee tweets. each is a sorted list by nature of tweet time
        //take one most recent from each followee list, add them to a maxHeap
        for(int followeeId : followsMap.get(userId)){
            List<Tweet> tList = tweetsMap.getOrDefault(followeeId, new ArrayList<>());

            if(tList.size() > 0){
                Tweet recent = tList.get(tList.size() - 1);
                recentTweets.offer(new TweetEntry(recent.tweetId, recent.time, followeeId, tList.size() - 1));
            }
        }

        //Merge lists to get 10 most recent
        //heap.poll() and get the prev tweet from that specific user's list
        while(feed.size() < 10 && recentTweets.size() > 0){
            TweetEntry entry = recentTweets.poll();
            feed.add(entry.tweetId);
            int prevIndex = entry.userIndex - 1;

            List<Tweet> tList = tweetsMap.get(entry.userId);
            if(prevIndex >= 0 && tList.size() > prevIndex){
                Tweet recent = tList.get(prevIndex);
                recentTweets.offer(new TweetEntry(recent.tweetId, recent.time, entry.userId, prevIndex));
            }
        }

        return feed;

    }
    
    public void follow(int followerId, int followeeId) {
        followsMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followsMap.containsKey(followerId)){
            followsMap.get(followerId).remove(followeeId);
        }
    }
}

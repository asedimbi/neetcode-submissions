/*
k -> v1, t1 | v2, t2 | v3, t3 ...

get (k, T) retrieves a v such that t <= T, most recent t which is <= T

if there is no key, or if there is no t <= T, then return ""

ts are numbers
vs are strings

T need not be most recent. can be any number.


if it were get latest always, we could simpley replace every key when there is a new time
if it were exactly equal to a t1,t2, t3... etc, we could use a map of maps
its not exactly equal.
if we store as array list -> O(n) traverse and find the neares t <= T


O(logn) -> binary search

will there be gaps in t? 1, 4, 5, 7.. possible
so cant store in a continuous array.

binary search needs sorted array. ok strictly increasing is a given condition.
not even equal.

default we have a sorted array.
array list. (val, time)

Map<String, ArrayList<TimeEntry>>

make a class?
TimeEntry{

    String v;
    int t;

}

find key,
binary search on the ArrayList
l, r, mid

mid will not be exactly equal always
t_mid <= T

1 2 3  4   6 7  find 5
      l,r
       m
       l crosses r

ok, equals or crosses r
*/
class TimeMap {

    class TimeEntry{
        String v;
        int t;

        public TimeEntry(String v, int t){
            this.v = v;
            this.t = t;
        }
    }

    Map<String, List<TimeEntry>> tMap = new HashMap<>();

    public TimeMap() {        
    }
    
    public void set(String key, String value, int timestamp) {

        tMap.computeIfAbsent(key, k -> new ArrayList<>()).add(
            new TimeEntry(value, timestamp)
        );
        
    }
    
    public String get(String key, int timestamp) {

        if(!tMap.containsKey(key)){
            return "";
        }

        List<TimeEntry> pairs = tMap.get(key);
        if(timestamp < pairs.get(0).t){
            return "";
        }

        //binary search
        int l = 0;
        int r = pairs.size() - 1;
        int prev = -1;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            TimeEntry entry = pairs.get(mid);

            if(entry.t == timestamp) {
                return entry.v;
            } else if (entry.t < timestamp) {
                prev = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }

        }

        return prev == -1 ? "" : pairs.get(prev).v;    
        
    }
}

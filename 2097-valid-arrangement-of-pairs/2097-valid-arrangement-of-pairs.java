class Solution {
    public int[][] validArrangement(int[][] pairs) {
       Map<Integer, Deque<Integer>> grap=new HashMap<>();
       Map<Integer, Integer> deg = new HashMap<>();
       for(int[] p:pairs){
        grap.computeIfAbsent(p[0], k->new ArrayDeque()).add(p[1]);
        deg.merge(p[0],1, Integer::sum);
        deg.merge(p[1],-1, Integer::sum);

       }
       int st=pairs[0][0];
       for(Map.Entry<Integer, Integer>m:deg.entrySet()) {
        if(m.getValue()==1) {
            st=m.getKey();
            break;
        }
       }
       Deque<Integer> d=new ArrayDeque<>();
       List<Integer> path=new ArrayList<>();
       d.push(st);
       while(!d.isEmpty()) {
        Deque<Integer>ne=grap.get(d.peek());
        if(ne!=null && !ne.isEmpty()) {
 d.push(ne.poll());
        }
        else{
            path.add(d.pop());
        }
       }
       Collections.reverse(path);
       int[][] res = new int[pairs.length][];
        for(int i=0;i<pairs.length;i++) {
            res[i]=new int[]{path.get(i), path.get(i+1)};
        }
        return res;
    }
}
import java.util.*;

// JDK 17+ : java Mastery.java
public class Mastery {
    // @rain
    static long rain(int[] h) {
        int l=0, r=h.length-1, left=0, right=0;
        long water=0;
        while (l<=r) {
            left=Math.max(left,h[l]);
            right=Math.max(right,h[r]);
            if (left<=right) water+=left-h[l++];
            else water+=right-h[r--];
        }
        return water;
    }
    // @word
    static boolean possible(String s, Set<String> dict) {
        boolean[] ok=new boolean[s.length()+1];
        ok[0]=true;
        for (int i=0;i<s.length();i++) if (ok[i])
            for (String w:dict)
                if (!w.isEmpty() && s.startsWith(w,i))
                    ok[i+w.length()]=true;
        return ok[s.length()];
    }
    // @sentences
    static List<String> sentences(String s, List<String> dict,
                                  int i, Map<Integer,List<String>> memo) {
        if (i==s.length()) return List.of("");
        if (memo.containsKey(i)) return memo.get(i);
        List<String> out=new ArrayList<>();
        for (String w:dict) if (!w.isEmpty() && s.startsWith(w,i)) {
            for (String tail:sentences(s,dict,i+w.length(),memo))
                out.add(tail.isEmpty()?w:w+" "+tail);
        }
        memo.put(i,out);
        return out;
    }
    // @cool
    static long schedule(String jobs,int gap) {
        if (jobs.isEmpty()) return 0;
        int[] freq=new int[26];
        for (char c:jobs.toCharArray()) freq[c-'A']++;
        int peak=Arrays.stream(freq).max().orElseThrow();
        long ties=Arrays.stream(freq).filter(v->v==peak).count();
        return Math.max(jobs.length(),(peak-1L)*(gap+1L)+ties);
    }
    // @window
    static String cover(String s,String t) {
        if (t.isEmpty()) return "";
        int[] need=new int[128]; // ASCII
        for (int i=0;i<t.length();i++) need[t.charAt(i)]++;
        int missing=t.length(),l=0,best=s.length()+1,start=0;
        for (int r=0;r<s.length();r++) {
            if (need[s.charAt(r)]-- > 0) missing--;
            while (missing==0) {
                if (r-l+1<best) { best=r-l+1; start=l; }
                if (++need[s.charAt(l++)]>0) missing++;
            }
        }
        return best>s.length()?"":s.substring(start,start+best);
    }
    // @profit
    static long profit(int[][] jobs) { // start, end, profit
        Arrays.sort(jobs,Comparator.comparingInt(a->a[1]));
        long[] dp=new long[jobs.length+1];
        for (int i=0;i<jobs.length;i++) {
            int lo=0,hi=i;
            while (lo<hi) {
                int m=(lo+hi)>>>1;
                if (jobs[m][1]<=jobs[i][0]) lo=m+1;
                else hi=m;
            }
            dp[i+1]=Math.max(dp[i],dp[lo]+jobs[i][2]);
        }
        return dp[jobs.length];
    }
    // @distinct
    static long atMost(int[] a,int k) {
        if (k<0) return 0;
        Map<Integer,Integer> counts=new HashMap<>();
        long total=0; int l=0;
        for (int r=0;r<a.length;r++) {
            counts.merge(a[r],1,Integer::sum);
            while (counts.size()>k) {
                int v=a[l++];
                if (counts.merge(v,-1,Integer::sum)==0) counts.remove(v);
            }
            total+=r-l+1;
        }
        return total;
    }
    static long exact(int[] a,int k) {
        return k<=0?0:atMost(a,k)-atMost(a,k-1);
    }
    // @flights
    static long fare(int n,int[][] edges,int s,int t,int stops) {
        long[] d=new long[n]; Arrays.fill(d,Long.MAX_VALUE); d[s]=0;
        for (int i=0;i<=stops;i++) {
            long[] next=d.clone();
            for (int[] e:edges) if (d[e[0]]!=Long.MAX_VALUE)
                next[e[1]]=Math.min(next[e[1]],d[e[0]]+e[2]);
            d=next;
        }
        return d[t]==Long.MAX_VALUE?-1:d[t];
    }
    // @grid
    static int steps(int[][] g,int k) {
        int m=g.length,n=g[0].length;
        int[][] best=new int[m][n];
        for (int[] row:best) Arrays.fill(row,-1);
        Queue<int[]> q=new ArrayDeque<>();
        q.add(new int[]{0,0,k,0}); best[0][0]=k;
        int[] dir={0,1,0,-1,0};
        while (!q.isEmpty()) {
            int[] p=q.remove();
            if (p[0]==m-1 && p[1]==n-1) return p[3];
            for (int i=0;i<4;i++) {
                int r=p[0]+dir[i],c=p[1]+dir[i+1];
                if (r<0 || c<0 || r>=m || c>=n) continue;
                int left=p[2]-g[r][c];
                if (left<=best[r][c]) continue;
                best[r][c]=left;
                q.add(new int[]{r,c,left,p[3]+1});
            }
        }
        return -1;
    }
    // @ratio
    static class Ratios {
        int[] p,size; double[] w; // w[x] = x / parent[x]
        Ratios(int n) {
            p=new int[n]; size=new int[n]; w=new double[n];
            for(int i=0;i<n;i++){p[i]=i; size[i]=1; w[i]=1;}
        }
        int find(int x) {
            if (p[x]==x) return x;
            int parent=p[x],root=find(parent);
            w[x]*=w[parent]; p[x]=root;
            return root;
        }
        void join(int a,int b,double v) {
            int x=find(a),y=find(b);
            if(x==y) return;
            double ratio=v*w[b]/w[a]; // rootA / rootB
            if(size[x]<size[y]){
                p[x]=y; w[x]=ratio; size[y]+=size[x];
            } else {
                p[y]=x; w[y]=1/ratio; size[x]+=size[y];
            }
        }
        double query(int a,int b){
            return find(a)==find(b)?w[a]/w[b]:-1;
        }
    }
    // @range
    static class Range {
        int n; long[] t;
        Range(int[] a) {
            n=a.length; t=new long[2*n];
            for(int i=0;i<n;i++) t[n+i]=a[i];
            for(int i=n-1;i>0;i--) t[i]=t[2*i]+t[2*i+1];
        }
        void set(int i,long v){
            t[i+=n]=v;
            while(i>1){i/=2; t[i]=t[2*i]+t[2*i+1];}
        }
        long sum(int l,int r){ // [l,r)
            long s=0;
            for(l+=n,r+=n;l<r;l/=2,r/=2){
                if((l&1)==1) s+=t[l++];
                if((r&1)==1) s+=t[--r];
            }
            return s;
        }
    }
    // @tests
    static int count;
    static void check(boolean ok) {
        if(!ok) throw new AssertionError("case "+count);
        count++;
    }
    static void stress(){
        Random random=new Random(621);
        for(int z=0;z<1000;z++){
            int n=1+random.nextInt(8);
            int[] a=random.ints(n,0,6).toArray();
            int k=random.nextInt(5);
            int total=0,water=0;
            Range tree=new Range(a);
            for(int i=0;i<n;i++){
                int left=0,right=0;
                for(int j=0;j<=i;j++) left=Math.max(left,a[j]);
                for(int j=i;j<n;j++) right=Math.max(right,a[j]);
                water+=Math.min(left,right)-a[i];
                Set<Integer> seen=new HashSet<>();
                int sum=0;
                for(int j=i;j<n;j++){
                    seen.add(a[j]); sum+=a[j];
                    if(seen.size()==k) total++;
                    check(tree.sum(i,j+1)==sum);
                }
            }
            check(water==rain(a)); check(total==exact(a,k));
            int[][] jobs=new int[n][3];
            for(int[] j:jobs){
                j[0]=random.nextInt(8);j[1]=j[0]+1+random.nextInt(4);
                j[2]=random.nextInt(20);
            }
            int best=0;
            for(int mask=0;mask<(1<<n);mask++){
                int sum=0; boolean valid=true;
                for(int i=0;i<n;i++) if((mask&(1<<i))!=0){
                    sum+=jobs[i][2];
                    for(int j=0;j<i;j++) if((mask&(1<<j))!=0 &&
                        jobs[i][0]<jobs[j][1] && jobs[j][0]<jobs[i][1]) valid=false;
                }
                if(valid)best=Math.max(best,sum);
            }
            check(profit(jobs)==best);
        }
    }
    public static void main(String[] args){
        check(rain(new int[]{0,1,0,2,1,0,1,3,2,1,2,1})==6);
        check(possible("leetcode",Set.of("leet","code")));
        check(!possible("leetcodex",Set.of("leet","code")));
        check(sentences("catsanddog",List.of("cat","cats","and","sand","dog"),0,new HashMap<>())
            .equals(List.of("cat sand dog","cats and dog")));
        check(schedule("AAABBB",2)==8); check(schedule("ABCD",2)==4);
        check(cover("ADOBECODEBANC","ABC").equals("BANC"));
        check(cover("AB","AAB").equals(""));
        check(cover("ABA","AAB").equals("ABA"));
        check(profit(new int[][]{{1,3,50},{2,4,10},{3,5,40},{1,5,80}})==90);
        check(exact(new int[]{1,2,1,2,3},2)==7);
        int[][] flights={{0,1,2},{1,2,2},{0,2,9}};
        check(fare(3,flights,0,2,0)==9 && fare(3,flights,0,2,1)==4);
        int[][] g={{0,1,0},{0,0,1},{1,1,0}};
        check(steps(g,1)==4 && steps(g,0)==-1);
        Ratios r=new Ratios(4);r.join(0,1,2);r.join(1,2,3);
        check(Math.abs(r.query(0,2)-6)<1e-8 && r.query(1,3)==-1);
        Range t=new Range(new int[]{2,5,1,4,3,6,7,8});
        check(t.sum(1,6)==19); t.set(2,9); check(t.sum(1,6)==27);
        stress();
        System.out.println("PASS "+count+" checks");
    }
}

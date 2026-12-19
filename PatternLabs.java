import java.util.*;

public class PatternLabs {

// LC 1 • Do bills ka total ₹10
static int[] pair(int[] a, int target) {
    Map<Long,Integer> seen = new HashMap<>();
    for (int i=0; i<a.length; i++) {
        Integer j = seen.get((long)target-a[i]);
        if (j != null) return new int[]{j,i};
        seen.put((long)a[i],i);
    }
    return new int[0];
}

// LC 167 • Sorted price list
static int[] sortedPair(int[] a, int t) {
    int l=0, r=a.length-1;
    while (l<r) {
        long s=(long)a[l]+a[r];
        if (s==t) return new int[]{l+1,r+1};
        if (s<t) l++; else r--;
    }
    return new int[0];
}

// LC 3 • Duplicate aaya toh left kitna chalega?
static int unique(String s) {
    Map<Character,Integer> last=new HashMap<>();
    int l=0, best=0;
    for (int r=0; r<s.length(); r++) {
        Integer old=last.put(s.charAt(r),r);
        if (old!=null) l=Math.max(l,old+1);
        best=Math.max(best,r-l+1);
    }
    return best;
}

// LC 875 • Koko ki minimum speed
static int speed(int[] a, int h) {
    if (h<a.length) return -1;
    int lo=1, hi=Arrays.stream(a).max().orElseThrow();
    while (lo<hi) {
        int m=lo+(hi-lo)/2;
        long hours=0;
        for (int x:a) hours+=((long)x+m-1)/m;
        if (hours<=h) hi=m; else lo=m+1;
    }
    return lo;
}

// LC 739 • Garmi ke liye kitne din rukna hai?
static int[] warmer(int[] t) {
    Deque<Integer> st=new ArrayDeque<>();
    int[] ans=new int[t.length];
    for (int i=0;i<t.length;i++) {
        while (!st.isEmpty() && t[st.peek()]<t[i]) {
            int j=st.pop();
            ans[j]=i-j;
        }
        st.push(i);
    }
    return ans;
}

// LC 543 • Team hierarchy ka longest path
record Node(Node left, Node right) {}
static int diameter(Node root) {
    int[] best={0};
    height(root,best);
    return best[0];
}
static int height(Node n,int[] best) {
    if (n==null) return 0;
    int l=height(n.left(),best), r=height(n.right(),best);
    best[0]=Math.max(best[0],l+r);
    return 1+Math.max(l,r);
}

// LC 207 • Deploy ka order possible hai?
static boolean finish(int n,int[][] deps) {
    List<List<Integer>> g=new ArrayList<>();
    for(int i=0;i<n;i++) g.add(new ArrayList<>());
    int[] in=new int[n];
    for(int[] e:deps){g.get(e[1]).add(e[0]); in[e[0]]++;}
    Queue<Integer> q=new ArrayDeque<>();
    for(int i=0;i<n;i++) if(in[i]==0) q.add(i);
    int done=0;
    while(!q.isEmpty()){
        int u=q.remove(); done++;
        for(int v:g.get(u)) if(--in[v]==0) q.add(v);
    }
    return done==n;
}

// LC 787 • Sasti flight, limited stops
static long fare(int n,int[][] edges,int s,int t,int k) {
    long[] d=new long[n];
    Arrays.fill(d,Long.MAX_VALUE); d[s]=0;
    for(int i=0;i<=k;i++) {
        long[] next=d.clone();
        for(int[] e:edges) if(d[e[0]]!=Long.MAX_VALUE)
            next[e[1]]=Math.min(next[e[1]],d[e[0]]+e[2]);
        d=next;
    }
    return d[t]==Long.MAX_VALUE ? -1 : d[t];
}

// LC 322 • Minimum coins, greedy ka trap
static int coins(int[] c, int a) {
    int[] d=new int[a+1];
    Arrays.fill(d,a+1); d[0]=0;
    for(int x=1;x<=a;x++)
        for(int v:c) if(v<=x)
            d[x]=Math.min(d[x],1+d[x-v]);
    return d[a]>a ? -1 : d[a];
}

// LC 1143 • Do strings ka shared order
static int lcs(String a,String b){
    int m=a.length(), n=b.length();
    int[][] d=new int[m+1][n+1];
    for(int i=1;i<=m;i++) for(int j=1;j<=n;j++)
        d[i][j]=a.charAt(i-1)==b.charAt(j-1)
            ? 1+d[i-1][j-1]
            : Math.max(d[i-1][j],d[i][j-1]);
    return d[m][n];
}

// LC 28 • KMP mein mismatch ka reuse
static int search(String s,String p) {
    int m=p.length();
    if(m==0) return 0;
    int[] pi=new int[m];
    for(int i=1,j=0;i<m;i++) {
        while(j>0 && p.charAt(i)!=p.charAt(j)) j=pi[j-1];
        if(p.charAt(i)==p.charAt(j)) j++;
        pi[i]=j;
    }
    for(int i=0,j=0;i<s.length();i++) {
        while(j>0 && s.charAt(i)!=p.charAt(j)) j=pi[j-1];
        if(s.charAt(i)==p.charAt(j)) j++;
        if(j==m) return i-m+1;
    }
    return -1;
}

// LC 528 • Weighted lucky draw
static class Picker {
    final long[] p;
    Picker(int[] w){
        p=new long[w.length];
        for(int i=0;i<w.length;i++)
            p[i]=w[i]+(i==0?0:p[i-1]);
    }
    int owner(long ticket){
        int l=0,r=p.length-1;
        while(l<r){
            int m=l+(r-l)/2;
            if(p[m]>ticket) r=m; else l=m+1;
        }
        return l;
    }
    int pick(Random rng){return owner(rng.nextLong(p[p.length-1]));}
}
static int tests;
static void ok(boolean b){if(!b) throw new AssertionError(tests); tests++;}
public static void main(String[] args){
    ok(Arrays.equals(pair(new int[]{5,2,5},10),new int[]{0,2}));
    ok(pair(new int[]{5},10).length==0);
    ok(Arrays.equals(sortedPair(new int[]{1,2,4,7,11},9),new int[]{2,4}));
    ok(sortedPair(new int[]{1},2).length==0);
    ok(unique("abba")==2); ok(unique("")==0);
    ok(speed(new int[]{3,6,7,11},8)==4); ok(speed(new int[]{1,1},1)==-1);
    ok(Arrays.equals(warmer(new int[]{30,30,29,32,31}),new int[]{3,2,1,0,0}));
    ok(warmer(new int[]{}).length==0);
    Node l=new Node(null,null);
    ok(diameter(new Node(new Node(l,new Node(null,null)),new Node(null,null)))==3);
    ok(diameter(null)==0);
    ok(finish(4,new int[][]{{1,0},{2,0},{3,1},{3,2}}));
    ok(!finish(2,new int[][]{{1,0},{0,1}}));
    int[][] e={{0,1,2},{1,2,2},{0,2,9}};
    ok(fare(3,e,0,2,0)==9);ok(fare(3,e,0,2,1)==4);
    ok(coins(new int[]{1,3,4},6)==2);ok(coins(new int[]{2},3)==-1);
    ok(lcs("abcde","ace")==3);ok(lcs("","a")==0);
    ok(search("abababac","ababac")==2);ok(search("a","")==0);
    Picker picker=new Picker(new int[]{2,1,3});
    int[] hist=new int[3];
    for(int i=0;i<6;i++)hist[picker.owner(i)]++;
    ok(Arrays.equals(hist,new int[]{2,1,3}));
    Random r=new Random(28);
    for(int t=0;t<1000;t++){
        StringBuilder a=new StringBuilder(),b=new StringBuilder();
        for(int i=0;i<15;i++)a.append((char)('a'+r.nextInt(3)));
        for(int i=0;i<t%7;i++)b.append((char)('a'+r.nextInt(3)));
        ok(search(a.toString(),b.toString())==a.indexOf(b.toString()));
        int best=0;
        for(int i=0;i<a.length();i++){
            Set<Character> set=new HashSet<>();
            for(int j=i;j<a.length() && set.add(a.charAt(j));j++)best=Math.max(best,j-i+1);
        }
        ok(unique(a.toString())==best);
    }
    System.out.println("PASS "+tests);
}
}

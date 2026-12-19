import java.util.*;

public class VisualDSA {

// 1 • Two Sum
static int[] pair(int[] a, int target) {
    Map<Long,Integer> seen = new HashMap<>();
    for (int i=0; i<a.length; i++) {
        Integer j = seen.get((long)target-a[i]);
        if (j != null) return new int[]{j,i};
        seen.put((long)a[i],i);
    }
    return new int[0];
}

// 2 • Anagram signature
static boolean same(String a,String b){
    int[] f=new int[26];
    for(char x:a.toCharArray()) f[x-'a']++;
    for(char x:b.toCharArray()) f[x-'a']--;
    for(int v:f) if(v!=0) return false;
    return true;
}

// 3 • Kadane
static long kadane(int[] a){
    long end=a[0],best=end;
    for(int i=1;i<a.length;i++){
        end=Math.max(a[i],end+a[i]);
        best=Math.max(best,end);
    }
    return best;
}

// 4 • Product except self
static long[] others(int[] a){
    long[] b=new long[a.length];
    long p=1;
    for(int i=0;i<a.length;i++){ b[i]=p; p*=a[i]; }
    p=1;
    for(int i=a.length-1;i>=0;i--){
        b[i]*=p;
        p*=a[i];
    }
    return b;
}

// 5 • Insertion sort
static void insertSort(int[] a){
    for(int i=1;i<a.length;i++){
        int x=a[i],j=i;
        while(j>0 && a[j-1]>x){ a[j]=a[j-1]; j--; }
        a[j]=x;
    }
}

// 6 • Three-way partition
static void colors(int[] a){
    int l=0,i=0,r=a.length-1;
    while(i<=r){
        if(a[i]==0) swap(a,l++,i++);
        else if(a[i]==2) swap(a,i,r--);
        else i++;
    }
}
static void swap(int[] a,int i,int j){
    int x=a[i]; a[i]=a[j]; a[j]=x;
}

// 7 • Sorted pair
static int[] sortedPair(int[] a, int t) {
    int l=0, r=a.length-1;
    while (l<r) {
        long s=(long)a[l]+a[r];
        if (s==t) return new int[]{l+1,r+1};
        if (s<t) l++; else r--;
    }
    return new int[0];
}

// 8 • Container area
static long water(int[] a){
    int l=0,r=a.length-1; long best=0;
    while(l<r){
        best=Math.max(best,(long)(r-l)*Math.min(a[l],a[r]));
        if(a[l]<a[r]) l++; else r--;
    }
    return best;
}

// 9 • Fixed window
static long fixed(int[] a,int k){
    long s=0;
    for(int i=0;i<k;i++) s+=a[i];
    long best=s;
    for(int i=k;i<a.length;i++){
        s+=(long)a[i]-a[i-k];
        best=Math.max(best,s);
    }
    return best;
}

// 10 • Unique substring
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

// 11 • Prefix frequency
static long segments(int[] a,int k){
    Map<Long,Integer> f=new HashMap<>();
    f.put(0L,1); long sum=0,ans=0;
    for(int x:a){
        sum+=x;
        ans+=f.getOrDefault(sum-k,0);
        f.merge(sum,1,Integer::sum);
    }
    return ans;
}

// 12 • Window maximum
static int[] maxima(int[] a,int k){
    Deque<Integer> q=new ArrayDeque<>();
    int[] out=new int[a.length-k+1];
    for(int i=0;i<a.length;i++){
        if(!q.isEmpty() && q.peek()<=i-k) q.remove();
        while(!q.isEmpty() && a[q.peekLast()]<=a[i]) q.removeLast();
        q.add(i);
        if(i>=k-1) out[i-k+1]=a[q.peek()];
    }
    return out;
}

// 13 • Lower bound
static int lower(int[] a,int t){
    int l=0,r=a.length;
    while(l<r){ int m=l+(r-l)/2;
        if(a[m]>=t) r=m; else l=m+1;
    }
    return l;
}

// 14 • Answer search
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

// 15 • Interval merge
static List<int[]> merge(int[][] a){
    Arrays.sort(a,Comparator.comparingInt(x->x[0]));
    List<int[]> b=new ArrayList<>();
    for(int[] x:a){
        int[] last=b.isEmpty()?null:b.get(b.size()-1);
        if(last==null || x[0]>last[1]) b.add(x.clone());
        else last[1]=Math.max(last[1],x[1]);
    }
    return b;
}

// 16 • Greedy reach
static boolean jump(int[] a){
    long far=0;
    for(int i=0;i<a.length;i++){
        if(i>far) return false;
        far=Math.max(far,(long)i+a[i]);
    }
    return true;
}

// 17 • List reversal
static class Link { Link next; }
static Link reverse(Link cur){
    Link prev=null;
    while(cur!=null){ Link next=cur.next;
        cur.next=prev;
        prev=cur; cur=next;
    }
    return prev;
}

// 18 • Cycle detection
static boolean cycle(Link head){
    Link s=head,f=head;
    while(f!=null && f.next!=null){
        s=s.next; f=f.next.next;
        if(s==f) return true;
    }
    return false;
}

// 19 • Next warmer day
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

// 20 • Two stacks se queue
static class TwoStacks {
    Deque<Integer> in=new ArrayDeque<>(),out=new ArrayDeque<>();
    void add(int x){ in.push(x); }
    Integer poll(){
        if(out.isEmpty()) while(!in.isEmpty()) out.push(in.pop());
        return out.poll();
    }
}

// 21 • Postorder diameter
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

// 22 • BST search
record Tree(int key,Tree left,Tree right){}
static boolean contains(Tree n,int x){
    while(n!=null && n.key()!=x)
        n=x<n.key()?n.left():n.right();
    return n!=null;
}

// 23 • Lowest common ancestor
static Tree ancestor(Tree n,Tree a,Tree b){
    if(n==null || n==a || n==b) return n;
    Tree l=ancestor(n.left(),a,b),r=ancestor(n.right(),a,b);
    return l==null?r:r==null?l:n;
}

// 24 • Kth largest
static int kth(int[] a,int k){
    PriorityQueue<Integer> q=new PriorityQueue<>();
    for(int x:a){
        q.add(x);
        if(q.size()>k) q.remove();
    } return q.element();
}

// 25 • BFS distance
static int[] bfs(int[][] g,int s){
    int[] d=new int[g.length]; Arrays.fill(d,-1);
    Queue<Integer> q=new ArrayDeque<>(); q.add(s); d[s]=0;
    while(!q.isEmpty()){
        int u=q.remove();
        for(int v:g[u]) if(d[v]<0){
            d[v]=d[u]+1; q.add(v);
        }
    } return d;
}

// 26 • Kahn ordering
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

// 27 • Union by size
static class Groups {
    int[] p;
    Groups(int n){ p=new int[n]; Arrays.fill(p,-1); }
    int root(int x){ return p[x]<0?x:(p[x]=root(p[x])); }
    boolean join(int x,int y){
        x=root(x); y=root(y);
        if(x==y) return false;
        if(p[x]>p[y]){int t=x; x=y; y=t;}
        p[x]+=p[y]; p[y]=x; return true;
    }
}

// 28 • Bipartite coloring
static boolean twoTeams(int[][] g){
    int[] c=new int[g.length]; Queue<Integer> q=new ArrayDeque<>();
    for(int i=0;i<g.length;i++) if(c[i]==0){
        c[i]=1; q.add(i);
        while(!q.isEmpty()){
            int u=q.remove();
            for(int v:g[u]) if(c[v]==c[u]) return false;
            else if(c[v]==0){ c[v]=-c[u]; q.add(v); }
        }
    } return true;
}

// 29 • Dijkstra
static long[] shortest(int[][][] g,int s){
    long[] d=new long[g.length]; Arrays.fill(d,Long.MAX_VALUE);
    Queue<long[]> q=new PriorityQueue<>(Comparator.comparingLong(x->x[0]));
    d[s]=0; q.add(new long[]{0,s});
    while(!q.isEmpty()){
        long[] x=q.remove(); int u=(int)x[1];
        if(d[u]!=x[0]) continue;
        for(int[] e:g[u]){ int v=e[0]; long w=d[u]+e[1];
            if(w<d[v]){ d[v]=w; q.add(new long[]{w,v}); }
        }
    } return d;
}

// 30 • Bounded Bellman–Ford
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

// 31 • Bridge detection
static int bridges(int[][] g,int u,int parent,int[] tin,
                   int[] low,int[] clock){
    int ans=0;
    tin[u]=low[u]=++clock[0];
    for(int v:g[u]){
        if(v==parent) continue;
        if(tin[v]>0) low[u]=Math.min(low[u],tin[v]);
        else { ans+=bridges(g,v,u,tin,low,clock);
            if(low[v]>tin[u]) ans++;
            low[u]=Math.min(low[u],low[v]);
        }
    } return ans;
}

// 32 • Augmenting path
static boolean assign(int u,int[][] g,int[] owner,boolean[] seen){
    for(int j:g[u]) if(!seen[j]){
        seen[j]=true;
        if(owner[j]<0 || assign(owner[j],g,owner,seen)){
            owner[j]=u; return true;
        }
    } return false;
}

// 33 • Subset backtracking
static void subsets(int[] a,int i,List<Integer> p,List<List<Integer>> out){
    if(i==a.length){ out.add(new ArrayList<>(p)); return; }
    subsets(a,i+1,p,out);
    p.add(a[i]);
    subsets(a,i+1,p,out);
    p.remove(p.size()-1);
}

// 34 • House Robber
static long rob(int[] cash){
    long a=0,b=0;
    for(int x:cash){
        long next=Math.max(b,a+x);
        a=b; b=next;
    } return b;
}

// 35 • Unbounded coin change
static int coins(int[] c, int a) {
    int[] d=new int[a+1];
    Arrays.fill(d,a+1); d[0]=0;
    for(int x=1;x<=a;x++)
        for(int v:c) if(v<=x)
            d[x]=Math.min(d[x],1+d[x-v]);
    return d[a]>a ? -1 : d[a];
}

// 36 • Grid paths
static long paths(int rows,int cols){
    long[] d=new long[cols]; d[0]=1;
    for(int i=0;i<rows;i++)
        for(int j=1;j<cols;j++) d[j]+=d[j-1];
    return d[cols-1];
}

// 37 • Longest common subsequence
static int lcs(String a,String b){
    int m=a.length(), n=b.length();
    int[][] d=new int[m+1][n+1];
    for(int i=1;i<=m;i++) for(int j=1;j<=n;j++)
        d[i][j]=a.charAt(i-1)==b.charAt(j-1)
            ? 1+d[i-1][j-1]
            : Math.max(d[i-1][j],d[i][j-1]);
    return d[m][n];
}

// 38 • Interval DP
static long burst(int[] a){
    int n=a.length; long[][] d=new long[n][n];
    for(int gap=2;gap<n;gap++)
        for(int l=0;l+gap<n;l++){ int r=l+gap;
            for(int k=l+1;k<r;k++)
                d[l][r]=Math.max(d[l][r],d[l][k]+d[k][r]
                                  +1L*a[l]*a[k]*a[r]);
        }
    return d[0][n-1];
}

// 39 • Bitmask DP
static int visit(int[][] w){
    int n=w.length,all=1<<n; int[][] d=new int[all][n];
    for(int[] row:d) Arrays.fill(row,1000000000);
    d[1][0]=0;
    for(int m=1;m<all;m++) for(int u=0;u<n;u++)
        if(d[m][u]<1000000000) for(int v=0;v<n;v++)
            if((m&(1<<v))==0){ int t=m|(1<<v);
                d[t][v]=Math.min(d[t][v],d[m][u]+w[u][v]);
            }
    return Arrays.stream(d[all-1]).min().getAsInt();
}

// 40 • Tree rerooting
static long[] reroot(int[] p){
    int n=p.length; long[] ans=new long[n];
    int[] size=new int[n],depth=new int[n];
    for(int i=1;i<n;i++){
        depth[i]=depth[p[i]]+1; ans[0]+=depth[i];
    } Arrays.fill(size,1);
    for(int i=n-1;i>0;i--) size[p[i]]+=size[i];
    for(int i=1;i<n;i++) ans[i]=ans[p[i]]+n-2L*size[i];
    return ans;
}

// 41 • Trie prefix sharing
static class Trie {
    Map<Character,Trie> next=new HashMap<>(); boolean end;
    void add(String s){ Trie n=this;
        for(char c:s.toCharArray()) n=n.next.computeIfAbsent(c,k->new Trie());
        n.end=true;
    }
    boolean word(String s){ Trie n=this;
        for(char c:s.toCharArray()){ n=n.next.get(c); if(n==null)return false; }
        return n.end;
    }
}

// 42 • KMP fallback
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

// 43 • Fenwick tree
static class Bit {
    long[] t;
    Bit(int n){t=new long[n+1];}
    void add(int i,int x){ if(i<1)throw new IllegalArgumentException();
        for(;i<t.length;i+=i&-i)t[i]+=x;
    }
    long sum(int i){ long s=0;
        for(;i>0;i-=i&-i)s+=t[i];
        return s;
    }
}

// 44 • Sparse table
static int rmq(int[] a,int l,int r){
    int h=32-Integer.numberOfLeadingZeros(a.length);
    int[][] d=new int[h][a.length]; d[0]=a;
    for(int k=1;k<h;k++) for(int i=0;i+(1<<k)<=a.length;i++){
        int half=1<<(k-1);
        d[k][i]=Math.min(d[k-1][i],d[k-1][i+half]);
    } int k=31-Integer.numberOfLeadingZeros(r-l+1);
    return Math.min(d[k][l],d[k][r-(1<<k)+1]);
}

// 45 • LRU cache
static String cacheDemo(){
    Map<String,Integer> m=new LinkedHashMap<>(4,0.75f,true);
    m.put("A",1); m.put("B",2);
    m.get("A");
    m.put("C",3);
    if(m.size()>2) m.remove(m.keySet().iterator().next());
    return m.keySet().toString();
}

// 46 • Fisher–Yates shuffle
static void shuffle(int[] a,Random rng){
    for(int i=a.length-1;i>0;i--){
        int j=rng.nextInt(i+1);
        swap(a,i,j);
    }
}

// 47 • Reservoir sampling
static int[] reservoir(int[] a,int k,Random rng){
    int[] b=Arrays.copyOf(a,k);
    for(int i=k;i<a.length;i++){
        int j=rng.nextInt(i+1);
        if(j<k)b[j]=a[i];
    }
    return b;
}

// 48 • Treap rotation
static class TNode {
    int key,priority; TNode left,right;
    TNode(int k,int p){key=k; priority=p;}
}
static TNode rotateRight(TNode y){ TNode x=y.left;
    y.left=x.right;
    x.right=y;
    return x;
}

// 49 • Variables aur array
static long total(int[] a){
    long total=0;
    for(int i=0;i<a.length;i++){
        total+=a[i];
    }
    return total;
}

// 50 • Condition aur function
static int firstEven(int[] a){
    for(int i=0;i<a.length;i++){
        if(a[i]%2==0) return i;
    }
    return -1;
}

// 51 • Reference aur copy
static int alias(){
    int[] a={3,8},b=a;
    int[] c=a.clone();
    b[0]=9;
    return a[0]-c[0];
}

// 52 • Recursion aur call stack
static long sum(int n){
    if(n==0) return 0;
    return n+sum(n-1);
}

// 53 • Bloom filter
static boolean maybe(int[][] inserted,int[] query){
    BitSet bits=new BitSet();
    for(int[] row:inserted) for(int i:row) bits.set(i);
    for(int i:query) if(!bits.get(i)) return false;
    return true;
}

// 54 • Count-Min Sketch
static int estimate(int[][] events,int[] q){
    int[][] t=new int[q.length][3];
    for(int[] e:events) for(int r=0;r<q.length;r++) t[r][e[r]]++;
    int best=Integer.MAX_VALUE;
    for(int r=0;r<q.length;r++) best=Math.min(best,t[r][q[r]]);
    return best;
}

// 55 • HyperLogLog registers
static int[] unite(int[] a,int[] b){
    int[] out=a.clone();
    for(int i=0;i<a.length;i++) out[i]=Math.max(a[i],b[i]);
    return out;
}

// 56 • MinHash similarity
static double similarity(int[] a,int[] b){
    int same=0;
    for(int i=0;i<a.length;i++) if(a[i]==b[i]) same++;
    return (double)same/a.length;
}

// 57 • Set bits
static int bits(int n){
    int count=0;
    while(n!=0){ n&=n-1; count++; }
    return count;
}

// 58 • Meet in the middle
static boolean halves(long[] left,long[] right,long t){
    Set<Long> seen=new HashSet<>();
    for(long s:left) seen.add(s);
    for(long s:right) if(seen.contains(t-s)) return true;
    return false;
}

// 59 • Coordinate compression
static int[] ranks(int[] a){
    int[] b=Arrays.stream(a).distinct().sorted().toArray();
    int[] r=new int[a.length];
    for(int i=0;i<a.length;i++) r[i]=1+Arrays.binarySearch(b,a[i]);
    return r;
}

// 60 • Euler subtree interval
static int flatten(int[][] children,int u,int[] in,int[] out,int t){
    in[u]=t++;
    for(int v:children[u]) t=flatten(children,v,in,out,t);
    out[u]=t;
    return t;
}
static boolean sortedCheck(){
    int[] a={4,2,3};insertSort(a);
    return Arrays.equals(a,new int[]{2,3,4});
}
static boolean colorsCheck(){
    int[] a={2,1,0}; colors(a);
    return Arrays.equals(a,new int[]{0,1,2});
}
static boolean reverseCheck(){
    Link a=new Link(),b=new Link(),c=new Link();
    a.next=b;b.next=c;return reverse(a)==c && c.next==b && b.next==a && a.next==null;
}
static boolean cycleCheck(){
    Link a=new Link(),b=new Link(),c=new Link(),d=new Link();
    a.next=b;b.next=c;c.next=d;d.next=b;
    return cycle(a) && !cycle(new Link());
}
static boolean queueCheck(){
    TwoStacks q=new TwoStacks();q.add(10);q.add(20);
    if(q.poll()!=10)return false;
    q.add(30);return q.poll()==20 && q.poll()==30 && q.poll()==null;
}
static Tree tree(){
    return new Tree(8,new Tree(3,new Tree(1,null,null),new Tree(6,null,null)),new Tree(10,null,null));
}
static boolean ancestorCheck(){
    Tree n=tree(),a=n.left();return ancestor(n,a.left(),a.right())==a;
}
static boolean groupCheck(){
    Groups g=new Groups(3);return g.join(0,1)&&g.join(1,2)&&!g.join(0,2);
}
static boolean matchCheck(){
    int[] owner={-1,-1};int[][] g={{0,1},{0}};
    return assign(0,g,owner,new boolean[2])&&assign(1,g,owner,new boolean[2])&&owner[0]==1&&owner[1]==0;
}
static boolean subsetCheck(){
    List<List<Integer>> out=new ArrayList<>();
    subsets(new int[]{1,2},0,new ArrayList<>(),out);
    return out.toString().equals("[[], [2], [1], [1, 2]]");
}
static boolean trieCheck(){
    Trie t=new Trie();t.add("car");t.add("cat");
    return t.word("cat")&&t.word("car")&&!t.word("ca");
}
static boolean bitCheck(){
    Bit t=new Bit(5);int[] a={3,1,4,2,5};
    for(int i=1;i<=5;i++)t.add(i,a[i-1]);
    t.add(3,2);return t.sum(4)-t.sum(1)==9;
}
static Random draws(int... list){
    return new Random(){int i;public int nextInt(int bound){
        int j=list[i++];if(j<0||j>=bound)throw new AssertionError();return j;
    }};
}
static boolean shuffleCheck(){
    int[] a={1,2,3};shuffle(a,draws(0,1));return Arrays.equals(a,new int[]{3,2,1});
}
static boolean sampleCheck(){
    return Arrays.equals(reservoir(new int[]{1,2,3,4},2,draws(1,2)),new int[]{1,3});
}
static boolean rotateCheck(){
    TNode y=new TNode(8,4),x=new TNode(3,9),z=new TNode(6,1);
    y.left=x;x.right=z;return rotateRight(y)==x&&x.right==y&&y.left==z;
}
static boolean eulerCheck(){
    int[] a=new int[5],b=new int[5];
    flatten(new int[][]{{1,2},{3,4},{},{},{}},0,a,b,0);return a[1]==1&&b[1]==4;
}
public static void main(String[] args){
    if(!(Arrays.equals(pair(new int[]{5,2,5},10),new int[]{0,2}))) throw new AssertionError("1");
    if(!(same("eat","tea") && !same("eat","tee"))) throw new AssertionError("2");
    if(!(kadane(new int[]{-4,3,-1,5})==7 && kadane(new int[]{-8,-2})==-2)) throw new AssertionError("3");
    if(!(Arrays.equals(others(new int[]{2,0,4}),new long[]{0,8,0}))) throw new AssertionError("4");
    if(!(sortedCheck())) throw new AssertionError("5");
    if(!(colorsCheck())) throw new AssertionError("6");
    if(!(Arrays.equals(sortedPair(new int[]{1,2,4,7,11},9),new int[]{2,4}))) throw new AssertionError("7");
    if(!(water(new int[]{1,5,4,3})==6)) throw new AssertionError("8");
    if(!(fixed(new int[]{4,1,7,2},2)==9)) throw new AssertionError("9");
    if(!(unique("abba")==2)) throw new AssertionError("10");
    if(!(segments(new int[]{1,-1,1},1)==3)) throw new AssertionError("11");
    if(!(Arrays.equals(maxima(new int[]{4,2,5,1,3},3),new int[]{5,5,5}))) throw new AssertionError("12");
    if(!(lower(new int[]{1,3,3,7},3)==1)) throw new AssertionError("13");
    if(!(speed(new int[]{3,6,7,11},8)==4)) throw new AssertionError("14");
    if(!(Arrays.deepEquals(merge(new int[][]{{1,4},{2,3},{4,6},{8,9}}).toArray(),new int[][]{{1,6},{8,9}}))) throw new AssertionError("15");
    if(!(jump(new int[]{2,3,1,1,4}) && !jump(new int[]{3,2,1,0,4}))) throw new AssertionError("16");
    if(!(reverseCheck())) throw new AssertionError("17");
    if(!(cycleCheck())) throw new AssertionError("18");
    if(!(Arrays.equals(warmer(new int[]{30,30,29,32,31}),new int[]{3,2,1,0,0}))) throw new AssertionError("19");
    if(!(queueCheck())) throw new AssertionError("20");
    if(!(diameter(new Node(new Node(new Node(null,null),new Node(null,null)),new Node(null,null)))==3)) throw new AssertionError("21");
    if(!(contains(tree(),6) && !contains(tree(),7))) throw new AssertionError("22");
    if(!(ancestorCheck())) throw new AssertionError("23");
    if(!(kth(new int[]{4,1,7,5},2)==5)) throw new AssertionError("24");
    if(!(Arrays.equals(bfs(new int[][]{{1,2},{3},{3},{}},0),new int[]{0,1,1,2}))) throw new AssertionError("25");
    if(!(finish(4,new int[][]{{1,0},{2,0},{3,1},{3,2}}))) throw new AssertionError("26");
    if(!(groupCheck())) throw new AssertionError("27");
    if(!(!twoTeams(new int[][]{{1,2},{0,2},{0,1}}))) throw new AssertionError("28");
    if(!(shortest(new int[][][]{{{1,5},{2,1}},{},{{1,2}}},0)[1]==3)) throw new AssertionError("29");
    if(!(fare(3,new int[][]{{0,1,2},{1,2,2},{0,2,9}},0,2,1)==4)) throw new AssertionError("30");
    if(!(bridges(new int[][]{{1,2},{0,2},{1,0,3},{2}},0,-1,new int[4],new int[4],new int[1])==1)) throw new AssertionError("31");
    if(!(matchCheck())) throw new AssertionError("32");
    if(!(subsetCheck())) throw new AssertionError("33");
    if(!(rob(new int[]{2,7,9,3,1})==12)) throw new AssertionError("34");
    if(!(coins(new int[]{1,3,4},6)==2)) throw new AssertionError("35");
    if(!(paths(2,3)==3)) throw new AssertionError("36");
    if(!(lcs("ab","acb")==2)) throw new AssertionError("37");
    if(!(burst(new int[]{1,3,1,5,1})==35)) throw new AssertionError("38");
    if(!(visit(new int[][]{{0,2,5},{2,0,1},{5,1,0}})==3)) throw new AssertionError("39");
    if(!(Arrays.equals(reroot(new int[]{-1,0,1,1}),new long[]{5,3,5,5}))) throw new AssertionError("40");
    if(!(trieCheck())) throw new AssertionError("41");
    if(!(search("abababac","ababac")==2)) throw new AssertionError("42");
    if(!(bitCheck())) throw new AssertionError("43");
    if(!(rmq(new int[]{7,2,5,1,6},1,3)==1)) throw new AssertionError("44");
    if(!(cacheDemo().equals("[A, C]"))) throw new AssertionError("45");
    if(!(shuffleCheck())) throw new AssertionError("46");
    if(!(sampleCheck())) throw new AssertionError("47");
    if(!(rotateCheck())) throw new AssertionError("48");
    if(!(total(new int[]{20,30,50})==100)) throw new AssertionError("49");
    if(!(firstEven(new int[]{9,4,7})==1 && firstEven(new int[]{1,3})==-1)) throw new AssertionError("50");
    if(!(alias()==6)) throw new AssertionError("51");
    if(!(sum(3)==6)) throw new AssertionError("52");
    if(!(maybe(new int[][]{{1,4},{4,6}},new int[]{1,6}) && !maybe(new int[][]{{1,4}},new int[]{1,2}))) throw new AssertionError("53");
    if(!(estimate(new int[][]{{0,1},{0,1},{0,2}},new int[]{0,1})==2)) throw new AssertionError("54");
    if(!(Arrays.equals(unite(new int[]{2,0,3},new int[]{1,4,3}),new int[]{2,4,3}))) throw new AssertionError("55");
    if(!(similarity(new int[]{2,5,1,7},new int[]{2,6,1,4})==0.5)) throw new AssertionError("56");
    if(!(bits(13)==3)) throw new AssertionError("57");
    if(!(halves(new long[]{0,2,5,7},new long[]{0,3,8,11},10))) throw new AssertionError("58");
    if(!(Arrays.equals(ranks(new int[]{90,-5,90,12}),new int[]{3,1,3,2}))) throw new AssertionError("59");
    if(!(eulerCheck())) throw new AssertionError("60");
    System.out.println("PASS 60 lessons");
}
}

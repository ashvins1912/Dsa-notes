import java.util.*;

// Run with JDK 17 or 21: java DsaLab.java
public class DsaLab {
    // Prefix count. Sum aur total matches int se bade ho sakte hain.
    static long count(int[] a, int k) {
        Map<Long,Integer> freq = new HashMap<>();
        freq.put(0L,1);
        long sum=0, ans=0;
        for (int x:a) {
            sum+=x;
            ans+=freq.getOrDefault(sum-k,0);
            freq.merge(sum,1,Integer::sum);
        }
        return ans;
    }
    static int shortest(int[] a, int k) {
        int n=a.length, best=n+1;
        long[] p=new long[n+1];
        Deque<Integer> q=new ArrayDeque<>();
        for(int r=0;r<=n;r++) {
            if(r>0) p[r]=p[r-1]+a[r-1];
            while(!q.isEmpty() && p[r]-p[q.peekFirst()]>=k)
                best=Math.min(best,r-q.removeFirst());
            while(!q.isEmpty() && p[q.peekLast()]>=p[r]) q.removeLast();
            q.addLast(r);
        }
        return best>n ? -1 : best;
    }
    // Capacity fixed hai. Head next read hai, size se full/empty distinguish karo.
    static class Ring {
        final int[] a;
        int head,size;
        Ring(int cap) {
            if(cap<1) throw new IllegalArgumentException();
            a=new int[cap];
        }
        boolean offer(int x) {
            if(size==a.length) return false;
            a[(head+size)%a.length]=x;
            size++;
            return true;
        }
        Integer poll() {
            if(size==0) return null;
            int v=a[head];
            head=(head+1)%a.length;
            size--;
            return v;
        }
    }
    static class DSU {
        int[] p,size;
        DSU(int n) {
            p=new int[n]; size=new int[n];
            for(int i=0;i<n;i++){p[i]=i; size[i]=1;}
        }
        int find(int x) {
            while(p[x]!=x){p[x]=p[p[x]]; x=p[x];}
            return x;
        }
        boolean join(int a,int b) {
            a=find(a); b=find(b);
            if(a==b) return false;
            if(size[a]<size[b]){int t=a;a=b;b=t;}
            p[b]=a; size[a]+=size[b]; return true;
        }
    }
    static class BIT {
        long[] t;
        BIT(int n){t=new long[n+1];}
        void add(int i,long delta) { // 1-based
            if(i<1 || i>=t.length) throw new IndexOutOfBoundsException();
            for(;i<t.length;i+=i&-i) t[i]+=delta;
        }
        long prefix(int i) {
            if(i<0 || i>=t.length) throw new IndexOutOfBoundsException();
            long s=0;
            for(;i>0;i-=i&-i) s+=t[i];
            return s;
        }
    }
    static class MinHeap {
        int[] a=new int[4]; int n;
        void push(int x) {
            if(n==a.length) a=Arrays.copyOf(a,2*n);
            int i=n++;
            while(i>0 && a[(i-1)/2]>x){a[i]=a[(i-1)/2];i=(i-1)/2;}
            a[i]=x;
        }
        int pop() {
            if(n==0) throw new NoSuchElementException();
            int v=a[0], x=a[--n], i=0;
            while(2*i+1<n) {
                int j=2*i+1;
                if(j+1<n && a[j+1]<a[j]) j++;
                if(a[j]>=x) break;
                a[i]=a[j]; i=j;
            }
            if(n>0) a[i]=x;
            return v;
        }
    }
    // Teaching Bloom filter for integer IDs. Non-adversarial demo only.
    static class Bloom {
        BitSet bits=new BitSet(); int m,h;
        Bloom(int m,int h) {
            if(m<=0 || h<=0) throw new IllegalArgumentException();
            this.m=m;this.h=h;
        }
        int pos(int x,int j) {
            int v=x+0x9e3779b9*(j+1);
            v^=v>>>16; v*=0x7feb352d; v^=v>>>15; v*=0x846ca68b;
            return Math.floorMod(v^(v>>>16),m);
        }
        void add(int x){for(int j=0;j<h;j++) bits.set(pos(x,j));}
        boolean maybe(int x){
            for(int j=0;j<h;j++) if(!bits.get(pos(x,j))) return false;
            return true;
        }
    }
    static int[] sample(Iterator<Integer> stream,int k,Random rng) {
        if(k<0)throw new IllegalArgumentException();
        int[] a=new int[k]; long seen=0;
        while(stream.hasNext()) {
            int x=stream.next();
            seen++;
            long j=seen<=k ? seen-1 : rng.nextLong(seen);
            if(j<k) a[(int)j]=x;
        }
        return Arrays.copyOf(a,(int)Math.min(seen,k));
    }
    static int checks;
    static void check(boolean b){if(!b)throw new AssertionError(checks); checks++;}
    public static void main(String[] args) {
        Random r=new Random(7123);
        for(int t=0;t<5000;t++) {
            int[] a=r.ints(r.nextInt(20),-5,6).toArray();
            int k=r.nextInt(21)-10, len=Integer.MAX_VALUE;
            long ways=0;
            for(int i=0;i<a.length;i++){
                long s=0;
                for(int j=i;j<a.length;j++){
                    s+=a[j];
                    if(s==k) ways++;
                    if(s>=k) len=Math.min(len,j-i+1);
                }
            }
            check(count(a,k)==ways);
            check(shortest(a,k)==(len==Integer.MAX_VALUE?-1:len));
        }
        check(count(new int[100000],0)==5000050000L);
        Ring queue=new Ring(7); Deque<Integer> ref=new ArrayDeque<>();
        MinHeap heap=new MinHeap(); PriorityQueue<Integer> pq=new PriorityQueue<>();
        BIT bit=new BIT(32); long[] arr=new long[32];
        DSU d=new DSU(32); int[] group=new int[32];
        for(int i=0;i<32;i++) group[i]=i;
        for(int t=0;t<5000;t++){
            int x=r.nextInt(100)-50;
            if(r.nextBoolean()) check(queue.offer(x)==(ref.size()<7 && ref.offer(x)));
            else check(Objects.equals(queue.poll(),ref.poll()));
            if(pq.isEmpty() || r.nextBoolean()){heap.push(x);pq.add(x);}
            else check(heap.pop()==pq.remove());
            int i=r.nextInt(32),j=r.nextInt(32);
            bit.add(i+1,x);arr[i]+=x;
            check(bit.prefix(j+1)==Arrays.stream(arr,0,j+1).sum());
            if(r.nextInt(20)==0) {
                int old=group[j], dest=group[i];
                check(d.join(i,j)==(old!=dest));
                for(int z=0;z<32;z++) if(group[z]==old)group[z]=dest;
            }
            check((d.find(i)==d.find(j))==(group[i]==group[j]));
        }
        while(!pq.isEmpty())check(heap.pop()==pq.remove());
        Bloom b=new Bloom(9600,7);
        for(int i=0;i<1000;i++)b.add(i);
        for(int i=0;i<1000;i++)check(b.maybe(i));
        int fp=0;
        for(int i=1000;i<11000;i++)if(b.maybe(i))fp++;
        System.out.println("Bloom absent positives: "+fp+"/10000");
        List<Integer> items=List.of(0,1,2,3,4);
        int[] hits=new int[5];
        for(int i=0;i<10000;i++){
            int[] s=sample(items.iterator(),2,r);
            check(s.length==2 && s[0]!=s[1]);
            for(int v:s) hits[v]++;
        }
        check(sample(items.iterator(),9,r).length==5);
        check(sample(items.iterator(),0,r).length==0);
        System.out.println("Reservoir inclusions: "+Arrays.toString(hits));
        System.out.println("PASS checks="+checks);
    }
}

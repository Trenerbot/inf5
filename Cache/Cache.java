import java.util.ArrayList;

public class Cache<T>{
    public int n;
    public ArrayList<T> cache;

    public Cache(int n){
        if (n >= 1) {
            this.n = n;
            this.cache = new ArrayList<T>(n);
        }
        else {
            throw new IllegalArgumentException("n <= 0");
        }
    }

    public void addelement(T element) {
        if(cache.size() >= n){
            cache.remove(0);
        }
        cache.add(element);
    }

    public void add(T item){
        addelement(item);
    }

    public boolean boolremove(T item){
        return cache.remove(item);
    }

    public boolean boolexists(T item){
        return cache.contains(item);
    }

    public T getFirst(){
        return cache.isEmpty() ? null : cache.get(0);
    }

    public T getLast(){
        return cache.isEmpty() ? null : cache.get(cache.size() - 1);
    }

    public T getItemByIndex(int i){
        return (i < 0 || i >= cache.size()) ? null : cache.get(i);
    }
}
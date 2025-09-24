// Sortable.java
public abstract class Sortable {
    // harus di-implement oleh subclass
    public abstract int compare(Sortable b);

    // Implementasi Shell sort yang menggunakan compare(...)
    public static void shell_sort(Sortable[] a) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Sortable temp = a[i];
                int j = i;
                // jika a[j-gap] > temp (menurut compare), geser ke kanan
                while (j >= gap && a[j - gap].compare(temp) > 0) {
                    a[j] = a[j - gap];
                    j -= gap;
                }
                a[j] = temp;
            }
        }
    }
}

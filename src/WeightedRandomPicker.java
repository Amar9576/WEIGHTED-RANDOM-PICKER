import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WeightedRandomPicker<T> {

    private final List<Item<T>> items;
    private final List<Long> cumulativeWeights;
    private final Random random;
    private final long totalWeight;


    public WeightedRandomPicker(List<Item<T>> items, Random random) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Items list cannot be null or empty."
            );
        }

        if (random == null) {
            throw new IllegalArgumentException(
                    "Random source cannot be null."
            );
        }

        this.items = new ArrayList<>();
        this.cumulativeWeights = new ArrayList<>();
        this.random = random;

        long cumulative = 0;


        for (Item<T> item : items) {

            if (item == null) {
                throw new IllegalArgumentException(
                        "Item cannot be null."
                );
            }


            if (item.weight < 0) {
                throw new IllegalArgumentException(
                        "Weight cannot be negative."
                );
            }


            // Ignore zero-weight items
            if (item.weight == 0) {
                continue;
            }


            cumulative += item.weight;

            this.items.add(item);
            this.cumulativeWeights.add(cumulative);
        }


        if (cumulative == 0) {
            throw new IllegalArgumentException(
                    "At least one item must have positive weight."
            );
        }


        this.totalWeight = cumulative;
    }



    public T pick() {

        long value = random.nextLong(totalWeight);


        int left = 0;
        int right = cumulativeWeights.size() - 1;


        while (left < right) {

            int mid = left + (right - left) / 2;


            if (value < cumulativeWeights.get(mid)) {
                right = mid;
            } 
            else {
                left = mid + 1;
            }
        }


        return items.get(left).item;
    }



    public static class Item<T> {

        private final T item;
        private final long weight;


        public Item(T item, long weight) {
            this.item = item;
            this.weight = weight;
        }
    }



    public static void main(String[] args) {


        List<Item<String>> fruits = List.of(

                new Item<>("Apple", 1),

                new Item<>("Banana", 3),

                new Item<>("Orange", 6)

        );


        WeightedRandomPicker<String> picker =
                new WeightedRandomPicker<>(
                        fruits,
                        new Random(10)
                );


        for (int i = 0; i < 10; i++) {

            System.out.println(
                    picker.pick()
            );
        }
    }
}
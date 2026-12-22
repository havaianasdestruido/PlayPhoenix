package android.support.v4.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class LruCacheRecoveryTest {
    @Test public void evictsLeastRecentlyUsedEntryWhenTrimmed() {
        LruCache<String, String> cache = new LruCache<>(2);
        cache.put("old", "one");
        cache.put("recent", "two");
        assertEquals("one", cache.get("old"));
        cache.put("new", "three");
        assertEquals("one", cache.get("old"));
        assertNull(cache.get("recent"));
        assertEquals(2, cache.size());
    }

    @Test public void evictAllRemovesEntriesAndCallsTrimPath() {
        LruCache<String, String> cache = new LruCache<>(2);
        cache.put("one", "1");
        cache.put("two", "2");
        cache.evictAll();
        assertEquals(0, cache.size());
        assertNull(cache.get("one"));
    }
}

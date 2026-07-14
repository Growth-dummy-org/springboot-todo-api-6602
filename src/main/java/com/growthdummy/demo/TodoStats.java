package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class TodoStats {

    private TodoStats() {
    }

    public static int count(List<Todo> items) {
        return items == null ? 0 : items.size();
    }
}

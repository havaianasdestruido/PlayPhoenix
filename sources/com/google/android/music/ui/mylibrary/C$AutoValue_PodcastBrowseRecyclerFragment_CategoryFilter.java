package com.google.android.music.ui.mylibrary;

import com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.ui.mylibrary.$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter extends PodcastBrowseRecyclerFragment.CategoryFilter {
    private final String displayName;
    private final String id;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter(String displayName, String id) {
        if (displayName == null) {
            throw new NullPointerException("Null displayName");
        }
        this.displayName = displayName;
        if (id == null) {
            throw new NullPointerException("Null id");
        }
        this.id = id;
    }

    @Override // com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.CategoryFilter
    public String displayName() {
        return this.displayName;
    }

    @Override // com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.CategoryFilter
    public String id() {
        return this.id;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PodcastBrowseRecyclerFragment.CategoryFilter) {
            PodcastBrowseRecyclerFragment.CategoryFilter categoryFilter = (PodcastBrowseRecyclerFragment.CategoryFilter) o;
            return this.displayName.equals(categoryFilter.displayName()) && this.id.equals(categoryFilter.id());
        }
        return false;
    }

    public int hashCode() {
        return ((this.displayName.hashCode() ^ 1000003) * 1000003) ^ this.id.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.mylibrary.$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends PodcastBrowseRecyclerFragment.CategoryFilter.Builder {
        private String displayName;
        private String id;

        @Override // com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.CategoryFilter.Builder
        public PodcastBrowseRecyclerFragment.CategoryFilter.Builder displayName(String displayName) {
            if (displayName == null) {
                throw new NullPointerException("Null displayName");
            }
            this.displayName = displayName;
            return this;
        }

        @Override // com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.CategoryFilter.Builder
        public PodcastBrowseRecyclerFragment.CategoryFilter.Builder id(String id) {
            if (id == null) {
                throw new NullPointerException("Null id");
            }
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.CategoryFilter.Builder
        public PodcastBrowseRecyclerFragment.CategoryFilter build() {
            String concat = this.displayName == null ? String.valueOf("").concat(" displayName") : "";
            if (this.id == null) {
                concat = String.valueOf(concat).concat(" id");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter(this.displayName, this.id);
        }
    }
}

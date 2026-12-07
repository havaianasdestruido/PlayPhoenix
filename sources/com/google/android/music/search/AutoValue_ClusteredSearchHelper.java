package com.google.android.music.search;

import android.content.Context;
import android.os.CancellationSignal;
import com.google.android.music.search.ClusteredSearchHelper;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
final class AutoValue_ClusteredSearchHelper extends ClusteredSearchHelper {
    private final CancellationSignal cancellationSignal;
    private final Context context;
    private final ExecutorService executor;
    private final int filterIndex;
    private final boolean globalSearch;
    private final int maxResults;
    private final List<String> projectionList;
    private final String query;
    private final int searchResultType;
    private final int timeoutInMillis;
    private final String voiceActionParam;

    private AutoValue_ClusteredSearchHelper(Context context, String query, int maxResults, String voiceActionParam, ExecutorService executor, List<String> projectionList, int timeoutInMillis, int filterIndex, boolean globalSearch, CancellationSignal cancellationSignal, int searchResultType) {
        this.context = context;
        this.query = query;
        this.maxResults = maxResults;
        this.voiceActionParam = voiceActionParam;
        this.executor = executor;
        this.projectionList = projectionList;
        this.timeoutInMillis = timeoutInMillis;
        this.filterIndex = filterIndex;
        this.globalSearch = globalSearch;
        this.cancellationSignal = cancellationSignal;
        this.searchResultType = searchResultType;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    Context getContext() {
        return this.context;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    String getQuery() {
        return this.query;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    int getMaxResults() {
        return this.maxResults;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    String getVoiceActionParam() {
        return this.voiceActionParam;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    ExecutorService getExecutor() {
        return this.executor;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    List<String> getProjectionList() {
        return this.projectionList;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    int getTimeoutInMillis() {
        return this.timeoutInMillis;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    int getFilterIndex() {
        return this.filterIndex;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    boolean isGlobalSearch() {
        return this.globalSearch;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    CancellationSignal getCancellationSignal() {
        return this.cancellationSignal;
    }

    @Override // com.google.android.music.search.ClusteredSearchHelper
    int getSearchResultType() {
        return this.searchResultType;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        String str = this.query;
        int i = this.maxResults;
        String str2 = this.voiceActionParam;
        String valueOf2 = String.valueOf(this.executor);
        String valueOf3 = String.valueOf(this.projectionList);
        int i2 = this.timeoutInMillis;
        int i3 = this.filterIndex;
        boolean z = this.globalSearch;
        String valueOf4 = String.valueOf(this.cancellationSignal);
        int i4 = this.searchResultType;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 235 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("ClusteredSearchHelper{context=");
        sb.append(valueOf);
        sb.append(", query=");
        sb.append(str);
        sb.append(", maxResults=");
        sb.append(i);
        sb.append(", voiceActionParam=");
        sb.append(str2);
        sb.append(", executor=");
        sb.append(valueOf2);
        sb.append(", projectionList=");
        sb.append(valueOf3);
        sb.append(", timeoutInMillis=");
        sb.append(i2);
        sb.append(", filterIndex=");
        sb.append(i3);
        sb.append(", globalSearch=");
        sb.append(z);
        sb.append(", cancellationSignal=");
        sb.append(valueOf4);
        sb.append(", searchResultType=");
        sb.append(i4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        CancellationSignal cancellationSignal;
        if (o == this) {
            return true;
        }
        if (o instanceof ClusteredSearchHelper) {
            ClusteredSearchHelper clusteredSearchHelper = (ClusteredSearchHelper) o;
            return this.context.equals(clusteredSearchHelper.getContext()) && this.query.equals(clusteredSearchHelper.getQuery()) && this.maxResults == clusteredSearchHelper.getMaxResults() && ((str = this.voiceActionParam) != null ? str.equals(clusteredSearchHelper.getVoiceActionParam()) : clusteredSearchHelper.getVoiceActionParam() == null) && this.executor.equals(clusteredSearchHelper.getExecutor()) && this.projectionList.equals(clusteredSearchHelper.getProjectionList()) && this.timeoutInMillis == clusteredSearchHelper.getTimeoutInMillis() && this.filterIndex == clusteredSearchHelper.getFilterIndex() && this.globalSearch == clusteredSearchHelper.isGlobalSearch() && ((cancellationSignal = this.cancellationSignal) != null ? cancellationSignal.equals(clusteredSearchHelper.getCancellationSignal()) : clusteredSearchHelper.getCancellationSignal() == null) && this.searchResultType == clusteredSearchHelper.getSearchResultType();
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.context.hashCode() ^ 1000003) * 1000003) ^ this.query.hashCode()) * 1000003) ^ this.maxResults) * 1000003;
        String str = this.voiceActionParam;
        int hashCode2 = (((((((((((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.executor.hashCode()) * 1000003) ^ this.projectionList.hashCode()) * 1000003) ^ this.timeoutInMillis) * 1000003) ^ this.filterIndex) * 1000003) ^ (this.globalSearch ? 1231 : 1237)) * 1000003;
        CancellationSignal cancellationSignal = this.cancellationSignal;
        return ((hashCode2 ^ (cancellationSignal != null ? cancellationSignal.hashCode() : 0)) * 1000003) ^ this.searchResultType;
    }

    /* loaded from: classes2.dex */
    static final class Builder extends ClusteredSearchHelper.Builder {
        private CancellationSignal cancellationSignal;
        private Context context;
        private ExecutorService executor;
        private Integer filterIndex;
        private Boolean globalSearch;
        private Integer maxResults;
        private List<String> projectionList;
        private String query;
        private Integer searchResultType;
        private Integer timeoutInMillis;
        private String voiceActionParam;

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder context(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder query(String query) {
            if (query == null) {
                throw new NullPointerException("Null query");
            }
            this.query = query;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder maxResults(int maxResults) {
            this.maxResults = Integer.valueOf(maxResults);
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder voiceActionParam(String voiceActionParam) {
            this.voiceActionParam = voiceActionParam;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder executor(ExecutorService executor) {
            if (executor == null) {
                throw new NullPointerException("Null executor");
            }
            this.executor = executor;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder projectionList(List<String> projectionList) {
            if (projectionList == null) {
                throw new NullPointerException("Null projectionList");
            }
            this.projectionList = projectionList;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder timeoutInMillis(int timeoutInMillis) {
            this.timeoutInMillis = Integer.valueOf(timeoutInMillis);
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder filterIndex(int filterIndex) {
            this.filterIndex = Integer.valueOf(filterIndex);
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder globalSearch(boolean globalSearch) {
            this.globalSearch = Boolean.valueOf(globalSearch);
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder cancellationSignal(CancellationSignal cancellationSignal) {
            this.cancellationSignal = cancellationSignal;
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
       public  public ClusteredSearchHelper.Builder searchResultType(int searchResultType) {
            this.searchResultType = Integer.valueOf(searchResultType);
            return this;
        }

        @Override // com.google.android.music.search.ClusteredSearchHelper.Builder
        public ClusteredSearchHelper autoBuild() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (this.query == null) {
                concat = String.valueOf(concat).concat(" query");
            }
            if (this.maxResults == null) {
                concat = String.valueOf(concat).concat(" maxResults");
            }
            if (this.executor == null) {
                concat = String.valueOf(concat).concat(" executor");
            }
            if (this.projectionList == null) {
                concat = String.valueOf(concat).concat(" projectionList");
            }
            if (this.timeoutInMillis == null) {
                concat = String.valueOf(concat).concat(" timeoutInMillis");
            }
            if (this.filterIndex == null) {
                concat = String.valueOf(concat).concat(" filterIndex");
            }
            if (this.globalSearch == null) {
                concat = String.valueOf(concat).concat(" globalSearch");
            }
            if (this.searchResultType == null) {
                concat = String.valueOf(concat).concat(" searchResultType");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ClusteredSearchHelper(this.context, this.query, this.maxResults.intValue(), this.voiceActionParam, this.executor, this.projectionList, this.timeoutInMillis.intValue(), this.filterIndex.intValue(), this.globalSearch.booleanValue(), this.cancellationSignal, this.searchResultType.intValue());
        }
    }
}

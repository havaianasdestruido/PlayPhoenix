package com.google.android.music.ui.url;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.ui.search.SearchUIController;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class SearchResultsAction implements MusicUrlAction {
    private static final Pattern SEARCH_RESULTS_QUERY_PATTERN = Pattern.compile(String.format(".*/%s/([^/]+).*", "search"));

    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/search/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(Uri uri, MusicUrlActionContext input) {
        Matcher matcher = SEARCH_RESULTS_QUERY_PATTERN.matcher(uri.getEncodedPath());
        if (matcher.matches()) {
            try {
                SearchUIController.showSearchFromExplicitQuery(input.getActivity(), URLDecoder.decode(matcher.group(1), "UTF-8"));
                return MusicUrlActionResult.newMustKeepActivityOpenForBackgroundWork();
            } catch (UnsupportedEncodingException e) {
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
                sb.append("Unable to issue search query with URI ");
                sb.append(valueOf);
                Log.e("SearchResultsAction", sb.toString(), e);
                showErrorToast(input.getActivity());
                return MusicUrlActionResult.newAllowActivityToFinish();
            }
        }
        String valueOf2 = String.valueOf(uri);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 28);
        sb2.append("Malformed search query URI: ");
        sb2.append(valueOf2);
        Log.e("SearchResultsAction", sb2.toString());
        showErrorToast(input.getActivity());
        return MusicUrlActionResult.newAllowActivityToFinish();
    }

    private void showErrorToast(Context context) {
        Toast.makeText(context, R.string.music_url_lookup_error, 1).show();
    }
}

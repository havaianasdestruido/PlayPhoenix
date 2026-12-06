package com.google.android.music.dial.model;

/* loaded from: classes.dex */
public class JoinSessionCommandJson extends JoinOrCreateSessionCommandJson {
    public JoinSessionCommandJson() {
        this.mHeader.mNamespace = "session:1";
        this.mHeader.mCommand = "joinSession";
    }
}

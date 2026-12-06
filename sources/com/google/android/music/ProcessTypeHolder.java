package com.google.android.music;

/* loaded from: classes.dex */
public interface ProcessTypeHolder {
    ProcessType getProcessType();

    void setProcessType(ProcessType process);

    /* loaded from: classes.dex */
    public enum ProcessType {
        UI(":ui"),
        MAIN(":main"),
        OTHER("");
        
        private final String processName;

        ProcessType(String processName) {
            this.processName = processName;
        }

        public String getProcessName() {
            return this.processName;
        }
    }
}

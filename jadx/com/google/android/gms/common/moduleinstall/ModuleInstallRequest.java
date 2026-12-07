package com.google.android.gms.common.moduleinstall;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.api.OptionalModuleApi;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import y5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ModuleInstallRequest {
    private final List zaa;

    @q0
    private final InstallStatusListener zab;

    @q0
    private final Executor zac;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class Builder {
        private final List zaa = new ArrayList();

        @q0
        private InstallStatusListener zab;

        @q0
        private Executor zac;

        @o0
        @a
        public Builder addApi(@o0 OptionalModuleApi optionalModuleApi) {
            this.zaa.add(optionalModuleApi);
            return this;
        }

        @o0
        public ModuleInstallRequest build() {
            return new ModuleInstallRequest(this.zaa, this.zab, this.zac, true, null);
        }

        @o0
        @a
        public Builder setListener(@o0 InstallStatusListener installStatusListener, @q0 Executor executor) {
            this.zab = installStatusListener;
            this.zac = executor;
            return this;
        }

        @o0
        @a
        public Builder setListener(@o0 InstallStatusListener installStatusListener) {
            return setListener(installStatusListener, null);
        }
    }

    /* synthetic */ ModuleInstallRequest(List list, InstallStatusListener installStatusListener, Executor executor, boolean z10, zac zacVar) {
        Preconditions.checkNotNull(list, "APIs must not be null.");
        Preconditions.checkArgument(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            Preconditions.checkNotNull(installStatusListener, "Listener must not be null when listener executor is set.");
        }
        this.zaa = list;
        this.zab = installStatusListener;
        this.zac = executor;
    }

    @o0
    public static Builder newBuilder() {
        return new Builder();
    }

    @o0
    public List<OptionalModuleApi> getApis() {
        return this.zaa;
    }

    @q0
    public InstallStatusListener getListener() {
        return this.zab;
    }

    @q0
    public Executor getListenerExecutor() {
        return this.zac;
    }
}
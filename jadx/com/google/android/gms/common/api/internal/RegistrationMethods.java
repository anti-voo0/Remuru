package com.google.android.gms.common.api.internal;

import androidx.annotation.o0;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import y5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class RegistrationMethods<A extends Api.AnyClient, L> {

    @o0
    @KeepForSdk
    public final RegisterListenerMethod<A, L> register;

    @o0
    public final UnregisterListenerMethod zaa;

    @o0
    public final Runnable zab;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    @KeepForSdk
    public static class Builder<A extends Api.AnyClient, L> {
        private RemoteCall zaa;
        private RemoteCall zab;
        private ListenerHolder zad;
        private Feature[] zae;
        private int zag;
        private Runnable zac = zacj.zaa;
        private boolean zaf = true;

        private Builder() {
        }

        @o0
        @KeepForSdk
        public RegistrationMethods<A, L> build() {
            Preconditions.checkArgument(this.zaa != null, "Must set register function");
            Preconditions.checkArgument(this.zab != null, "Must set unregister function");
            Preconditions.checkArgument(this.zad != null, "Must set holder");
            return new RegistrationMethods<>(new zack(this, this.zad, this.zae, this.zaf, this.zag), new zacl(this, (ListenerHolder.ListenerKey) Preconditions.checkNotNull(this.zad.getListenerKey(), "Key must not be null")), this.zac, null);
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> onConnectionSuspended(@o0 Runnable runnable) {
            this.zac = runnable;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> register(@o0 RemoteCall<A, TaskCompletionSource<Void>> remoteCall) {
            this.zaa = remoteCall;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> setAutoResolveMissingFeatures(boolean z10) {
            this.zaf = z10;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> setFeatures(@o0 Feature... featureArr) {
            this.zae = featureArr;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> setMethodKey(int i10) {
            this.zag = i10;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> unregister(@o0 RemoteCall<A, TaskCompletionSource<Boolean>> remoteCall) {
            this.zab = remoteCall;
            return this;
        }

        @o0
        @KeepForSdk
        @a
        public Builder<A, L> withHolder(@o0 ListenerHolder<L> listenerHolder) {
            this.zad = listenerHolder;
            return this;
        }

        /* synthetic */ Builder(zacm zacmVar) {
        }
    }

    /* synthetic */ RegistrationMethods(RegisterListenerMethod registerListenerMethod, UnregisterListenerMethod unregisterListenerMethod, Runnable runnable, zacn zacnVar) {
        this.register = registerListenerMethod;
        this.zaa = unregisterListenerMethod;
        this.zab = runnable;
    }

    @o0
    @KeepForSdk
    public static <A extends Api.AnyClient, L> Builder<A, L> builder() {
        return new Builder<>(null);
    }
}
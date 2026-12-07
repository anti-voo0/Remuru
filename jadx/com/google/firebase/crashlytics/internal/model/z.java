package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
/* JADX INFO: loaded from: classes5.dex */
final class z extends g0.f.d.AbstractC0955f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g0.f.d.e> f89183a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutsState.java */
    static final class b extends g0.f.d.AbstractC0955f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<g0.f.d.e> f89184a;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0955f.a
        public g0.f.d.AbstractC0955f a() {
            List<g0.f.d.e> list = this.f89184a;
            if (list != null) {
                return new z(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0955f.a
        public g0.f.d.AbstractC0955f.a b(List<g0.f.d.e> list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f89184a = list;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.AbstractC0955f
    @o0
    @a.InterfaceC1212a(name = "assignments")
    public List<g0.f.d.e> b() {
        return this.f89183a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.f.d.AbstractC0955f) {
            return this.f89183a.equals(((g0.f.d.AbstractC0955f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89183a.hashCode() ^ 1000003;
    }

    public String toString() {
        return androidx.camera.camera2.internal.d.a(new StringBuilder("RolloutsState{rolloutAssignments="), this.f89183a, "}");
    }

    private z(List<g0.f.d.e> list) {
        this.f89183a = list;
    }
}
package com.google.firebase.remoteconfig.interop.rollouts;

import androidx.annotation.o0;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_RolloutsState.java */
/* JADX INFO: loaded from: classes5.dex */
final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<d> f90129a;

    c(Set<d> set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f90129a = set;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.e
    @o0
    public Set<d> b() {
        return this.f90129a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f90129a.equals(((e) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f90129a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f90129a + "}";
    }
}
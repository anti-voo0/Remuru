package com.google.android.datatransport;

import androidx.annotation.q0;

/* JADX INFO: compiled from: AutoValue_ProductData.java */
/* JADX INFO: loaded from: classes3.dex */
final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f77225a;

    c(@q0 Integer num) {
        this.f77225a = num;
    }

    @Override // com.google.android.datatransport.i
    @q0
    public Integer a() {
        return this.f77225a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        Integer num = this.f77225a;
        Integer numA = ((i) obj).a();
        return num == null ? numA == null : num.equals(numA);
    }

    public int hashCode() {
        Integer num = this.f77225a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f77225a + "}";
    }
}
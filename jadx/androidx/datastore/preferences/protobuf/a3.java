package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: OneofInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f44803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f44804c;

    public a3(int i10, Field field, Field field2) {
        this.f44802a = i10;
        this.f44803b = field;
        this.f44804c = field2;
    }

    public Field a() {
        return this.f44803b;
    }

    public int b() {
        return this.f44802a;
    }

    public Field c() {
        return this.f44804c;
    }
}
package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.u;
import androidx.collection.j0;
import java.time.Instant;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: Timestamp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001)B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bB\u0011\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u001f\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\u001b¨\u0006+"}, d2 = {"Lcom/google/firebase/Timestamp;", "", "Landroid/os/Parcelable;", "", "seconds", "", "nanoseconds", "<init>", "(JI)V", "Ljava/util/Date;", "date", "(Ljava/util/Date;)V", "Ljava/time/Instant;", "time", "(Ljava/time/Instant;)V", "e", "()Ljava/util/Date;", "f", "()Ljava/time/Instant;", "other", "a", "(Lcom/google/firebase/Timestamp;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "c", "()J", "b", "I", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Timestamp implements Comparable<Timestamp>, Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f88077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f88076c = new b();

    @qd.l
    @JvmField
    public static final Parcelable.Creator<Timestamp> CREATOR = new a();

    /* JADX INFO: compiled from: Timestamp.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/google/firebase/Timestamp$a", "Landroid/os/Parcelable$Creator;", "Lcom/google/firebase/Timestamp;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/google/firebase/Timestamp;", "", "size", "", "b", "(I)[Lcom/google/firebase/Timestamp;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<Timestamp> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        @qd.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timestamp createFromParcel(@qd.l Parcel source) {
            Intrinsics.p(source, "source");
            return new Timestamp(source.readLong(), source.readInt());
        }

        @qd.l
        public Timestamp[] b(int i10) {
            return new Timestamp[i10];
        }

        @Override // android.os.Parcelable.Creator
        public Timestamp[] newArray(int i10) {
            return new Timestamp[i10];
        }
    }

    /* JADX INFO: compiled from: Timestamp.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/Timestamp$b;", "", "<init>", "()V", "Ljava/util/Date;", "Lkotlin/Pair;", "", "", "d", "(Ljava/util/Date;)Lkotlin/Pair;", "seconds", "nanoseconds", "", "e", "(JI)V", "Lcom/google/firebase/Timestamp;", "c", "()Lcom/google/firebase/Timestamp;", "Landroid/os/Parcelable$Creator;", "CREATOR", "Landroid/os/Parcelable$Creator;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<Long, Integer> d(Date date) {
            long j10 = 1000;
            long time = date.getTime() / j10;
            int time2 = (int) ((date.getTime() % j10) * ((long) 1000000));
            return time2 < 0 ? new Pair<>(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000)) : new Pair<>(Long.valueOf(time), Integer.valueOf(time2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(long j10, int i10) {
            if (i10 < 0 || i10 >= 1000000000) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Timestamp nanoseconds out of range: ", i10).toString());
            }
            if (-62135596800L > j10 || j10 >= 253402300800L) {
                throw new IllegalArgumentException(u.a("Timestamp seconds out of range: ", j10).toString());
            }
        }

        @JvmStatic
        @qd.l
        public final Timestamp c() {
            return new Timestamp(new Date());
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public Timestamp(long j10, int i10) {
        f88076c.e(j10, i10);
        this.f88077a = j10;
        this.f88078b = i10;
    }

    @JvmStatic
    @qd.l
    public static final Timestamp d() {
        return f88076c.c();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l Timestamp other) {
        Intrinsics.p(other, "other");
        return ComparisonsKt.o(this, other, new PropertyReference1Impl() { // from class: com.google.firebase.Timestamp.c
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            @qd.m
            public Object get(@qd.m Object obj) {
                return Long.valueOf(((Timestamp) obj).c());
            }
        }, new PropertyReference1Impl() { // from class: com.google.firebase.Timestamp.d
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            @qd.m
            public Object get(@qd.m Object obj) {
                return Integer.valueOf(((Timestamp) obj).b());
            }
        });
    }

    public final int b() {
        return this.f88078b;
    }

    public final long c() {
        return this.f88077a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @qd.l
    public final Date e() {
        return new Date((this.f88077a * ((long) 1000)) + ((long) (this.f88078b / 1000000)));
    }

    public boolean equals(@qd.m Object obj) {
        if (obj != this) {
            return (obj instanceof Timestamp) && compareTo((Timestamp) obj) == 0;
        }
        return true;
    }

    @qd.l
    @x0(26)
    public final Instant f() {
        Instant instantOfEpochSecond = Instant.ofEpochSecond(this.f88077a, this.f88078b);
        Intrinsics.o(instantOfEpochSecond, "ofEpochSecond(seconds, nanoseconds.toLong())");
        return instantOfEpochSecond;
    }

    public int hashCode() {
        long j10 = this.f88077a;
        return (((((int) j10) * 1369) + ((int) (j10 >> 32))) * 37) + this.f88078b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Timestamp(seconds=");
        sb2.append(this.f88077a);
        sb2.append(", nanoseconds=");
        return j0.a(sb2, this.f88078b, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@qd.l Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        dest.writeLong(this.f88077a);
        dest.writeInt(this.f88078b);
    }

    public Timestamp(@qd.l Date date) {
        Intrinsics.p(date, "date");
        b bVar = f88076c;
        Pair pairD = bVar.d(date);
        long jLongValue = ((Number) pairD.a()).longValue();
        int iIntValue = ((Number) pairD.b()).intValue();
        bVar.e(jLongValue, iIntValue);
        this.f88077a = jLongValue;
        this.f88078b = iIntValue;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @x0(26)
    public Timestamp(@qd.l Instant time) {
        this(time.getEpochSecond(), time.getNano());
        Intrinsics.p(time, "time");
    }
}
package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.navigation.g3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavTypeConverter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/navigation/serialization/b;", "", "<init>", "()V", "b", "c", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f59310a = new b();

    /* JADX INFO: compiled from: NavTypeConverter.android.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0014\u0010,\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/navigation/serialization/b$a;", "", "D", "Landroidx/navigation/r;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "r", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "s", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "v", "(Ljava/util/List;Ljava/util/List;)Z", "u", "(Ljava/util/List;)Ljava/util/List;", "p", "()Ljava/util/List;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/navigation/g3$c;", "Landroidx/navigation/g3$c;", "enumNavType", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumListType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1#2:177\n1557#3:178\n1628#3,3:179\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumListType\n*L\n161#1:178\n161#1:179,3\n*E\n"})
    public static final class a<D extends Enum<?>> extends androidx.navigation.r<List<? extends D>> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final g3.c<D> f59311t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            this.f59311t = new g3.c<>(type);
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return "List<" + this.f59311t.c() + "}>";
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return Intrinsics.g(this.f59311t, ((a) obj).f59311t);
            }
            return false;
        }

        public int hashCode() {
            return this.f59311t.hashCode();
        }

        @Override // androidx.navigation.r
        public Object n() {
            return EmptyList.f107855a;
        }

        @qd.l
        public List<D> p() {
            return EmptyList.f107855a;
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public List<D> b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof List) {
                return (List) obj;
            }
            return null;
        }

        @Override // androidx.navigation.g3
        @qd.l
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<D> o(@qd.l String value) {
            Intrinsics.p(value, "value");
            return CollectionsKt.l(this.f59311t.o(value));
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<D> j(@qd.l String value, @qd.m List<? extends D> list) {
            Intrinsics.p(value, "value");
            return list != null ? CollectionsKt.I4(list, o(value)) : o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m List<? extends D> list) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            bundle.putSerializable(key, list != null ? new ArrayList(list) : null);
        }

        @Override // androidx.navigation.r
        @qd.l
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public List<String> o(@qd.m List<? extends D> list) {
            if (list == null) {
                return EmptyList.f107855a;
            }
            List<? extends D> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Enum) it.next()).toString());
            }
            return arrayList;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public boolean m(@qd.m List<? extends D> list, @qd.m List<? extends D> list2) {
            return Intrinsics.g(list != null ? new ArrayList(list) : null, list2 != null ? new ArrayList(list2) : null);
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.serialization.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavTypeConverter.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/navigation/serialization/b$b;", "", "D", "Landroidx/navigation/serialization/b$c;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", "q", "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumNullableType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,176:1\n1#2:177\n1310#3,2:178\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumNullableType\n*L\n86#1:178,2\n*E\n"})
    public static final class C0488b<D extends Enum<?>> extends c<D> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.l
        private final Class<D> f59312u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0488b(@qd.l Class<D> type) {
            super(type);
            Intrinsics.p(type, "type");
            if (type.isEnum()) {
                this.f59312u = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.serialization.b.c, androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59312u.getName();
        }

        @Override // androidx.navigation.serialization.b.c
        @qd.m
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public D o(@qd.l String value) {
            Intrinsics.p(value, "value");
            D d10 = null;
            if (value.equals("null")) {
                return null;
            }
            D[] enumConstants = this.f59312u.getEnumConstants();
            Intrinsics.m(enumConstants);
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                D d11 = enumConstants[i10];
                D d12 = d11;
                Intrinsics.m(d12);
                if (StringsKt.c2(d12.name(), value, true)) {
                    d10 = d11;
                    break;
                }
                i10++;
            }
            D d13 = d10;
            if (d13 != null) {
                return d13;
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Enum value ", value, " not found for type ");
            sbA.append(this.f59312u.getName());
            sbA.append(org.apache.commons.io.j.f116242a);
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.android.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u0004\u0018\u00018\u00002\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/navigation/serialization/b$c;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/g3;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "o", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class c<D extends Serializable> extends g3<D> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final Class<D> f59313t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            this.f59313t = type;
            if (Serializable.class.isAssignableFrom(type)) {
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59313t.getName();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return Intrinsics.g(this.f59313t, ((c) obj).f59313t);
            }
            return false;
        }

        public int hashCode() {
            return this.f59313t.hashCode();
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            Object obj = bundle.get(key);
            if (obj instanceof Serializable) {
                return (D) obj;
            }
            return null;
        }

        @Override // androidx.navigation.g3
        @qd.m
        public D o(@qd.l String value) {
            Intrinsics.p(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m D d10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            bundle.putSerializable(key, this.f59313t.cast(d10));
        }
    }

    private b() {
    }
}
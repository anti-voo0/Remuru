package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.room.e3;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Data_.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 V2\u00020\u0001:\u0002QVB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0010\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0003\u0010\bJ,\u0010\f\u001a\u00028\u0000\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082\b¢\u0006\u0004\b\f\u0010\rJ\u007f\u0010\u0018\u001a\u0004\u0018\u00018\u0001\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\u0001\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\n\u001a\u00020\u00062Q\u0010\u0017\u001aM\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012.\u0012,\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00028\u00010\u000fH\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020+2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u0002012\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u000201¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u0002072\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u000207¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010?2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020#¢\u0006\u0004\bB\u0010CJ)\u0010F\u001a\u00020\u001a\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u00062\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000D¢\u0006\u0004\bF\u0010GJ \u0010H\u001a\u00020\u001a\"\u0006\b\u0000\u0010\t\u0018\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0080\b¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0010H\u0007¢\u0006\u0004\bJ\u0010KJ\u001a\u0010L\u001a\u00020\u001a2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010KJ\u000f\u0010O\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010PR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001f\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006W"}, d2 = {"Landroidx/work/g;", "", "other", "<init>", "(Landroidx/work/g;)V", "", "", "values", "(Ljava/util/Map;)V", "T", "key", "defaultValue", "p", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "TArray", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "size", "Lkotlin/Function1;", "index", "init", "constructor", "s", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "", "c", "(Ljava/lang/String;Z)Z", "", "d", "(Ljava/lang/String;)[Z", "", "e", "(Ljava/lang/String;B)B", "", "f", "(Ljava/lang/String;)[B", "k", "(Ljava/lang/String;I)I", "", "l", "(Ljava/lang/String;)[I", "", "n", "(Ljava/lang/String;J)J", "", "o", "(Ljava/lang/String;)[J", "", "i", "(Ljava/lang/String;F)F", "", "j", "(Ljava/lang/String;)[F", "", "g", "(Ljava/lang/String;D)D", "", "h", "(Ljava/lang/String;)[D", "q", "(Ljava/lang/String;)Ljava/lang/String;", "", "r", "(Ljava/lang/String;)[Ljava/lang/String;", "w", "()[B", "Ljava/lang/Class;", "klass", "u", "(Ljava/lang/String;Ljava/lang/Class;)Z", "t", "(Ljava/lang/String;)Z", "v", "()I", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Map;", "m", "()Ljava/util/Map;", "keyValueMap", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nData_.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Data_.kt\nandroidx/work/Data\n*L\n1#1,841:1\n55#1,2:842\n63#1,4:844\n55#1,2:848\n63#1,4:850\n55#1,2:854\n63#1,4:856\n55#1,2:860\n63#1,4:862\n55#1,2:866\n63#1,4:868\n55#1,2:872\n63#1,4:874\n63#1,4:878\n*S KotlinDebug\n*F\n+ 1 Data_.kt\nandroidx/work/Data\n*L\n76#1:842,2\n84#1:844,4\n93#1:848,2\n101#1:850,4\n110#1:854,2\n118#1:856,4\n127#1:860,2\n135#1:862,4\n144#1:866,2\n152#1:868,4\n161#1:872,2\n169#1:874,4\n185#1:878,4\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"MinMaxConstant"})
    public static final int f65004d = 10240;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f65005e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f65006f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f65007g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f65008h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte f65009i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f65010j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte f65011k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte f65012l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte f65013m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte f65014n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte f65015o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte f65016p = 11;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte f65017q = 12;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte f65018r = 13;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte f65019s = 14;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final short f65021u = -21521;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final short f65022v = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f65023a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final String f65020t = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f65002b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g f65003c = new a().a();

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010.J%\u00100\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040/¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J#\u00108\u001a\u00020\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000106¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b:\u0010\bJ\r\u0010;\u001a\u000202¢\u0006\u0004\b;\u0010<R\"\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010>¨\u0006?"}, d2 = {"Landroidx/work/g$a;", "", "<init>", "()V", "", "key", "value", "i", "(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/g$a;", "", "e", "(Ljava/lang/String;Z)Landroidx/work/g$a;", "", "f", "(Ljava/lang/String;[Z)Landroidx/work/g$a;", "", "g", "(Ljava/lang/String;B)Landroidx/work/g$a;", "", "h", "(Ljava/lang/String;[B)Landroidx/work/g$a;", "", "n", "(Ljava/lang/String;I)Landroidx/work/g$a;", "", "o", "(Ljava/lang/String;[I)Landroidx/work/g$a;", "", "p", "(Ljava/lang/String;J)Landroidx/work/g$a;", "", "q", "(Ljava/lang/String;[J)Landroidx/work/g$a;", "", "l", "(Ljava/lang/String;F)Landroidx/work/g$a;", "", "m", "(Ljava/lang/String;[F)Landroidx/work/g$a;", "", "j", "(Ljava/lang/String;D)Landroidx/work/g$a;", "", "k", "(Ljava/lang/String;[D)Landroidx/work/g$a;", "r", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/g$a;", "", "s", "(Ljava/lang/String;[Ljava/lang/String;)Landroidx/work/g$a;", "Landroidx/work/g;", "data", "c", "(Landroidx/work/g;)Landroidx/work/g$a;", "", "values", "d", "(Ljava/util/Map;)Landroidx/work/g$a;", "b", "a", "()Landroidx/work/g;", "", "Ljava/util/Map;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nData_.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Data_.kt\nandroidx/work/Data$Builder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,841:1\n215#2,2:842\n*S KotlinDebug\n*F\n+ 1 Data_.kt\nandroidx/work/Data$Builder\n*L\n469#1:842,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Map<String, Object> f65024a = new LinkedHashMap();

        private final a i(String str, Object obj) {
            this.f65024a.put(str, obj);
            return this;
        }

        @qd.l
        public final g a() {
            g gVar = new g((Map<String, ?>) this.f65024a);
            g.f65002b.f(gVar);
            return gVar;
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final a b(@qd.l String key, @qd.m Object obj) {
            Intrinsics.p(key, "key");
            Map<String, Object> map = this.f65024a;
            if (obj == null) {
                obj = null;
            } else {
                KClass kClassD = Reflection.d(obj.getClass());
                if (!(kClassD.equals(Reflection.d(Boolean.TYPE)) ? true : kClassD.equals(Reflection.d(Byte.TYPE)) ? true : kClassD.equals(Reflection.d(Integer.TYPE)) ? true : kClassD.equals(Reflection.d(Long.TYPE)) ? true : kClassD.equals(Reflection.d(Float.TYPE)) ? true : kClassD.equals(Reflection.d(Double.TYPE)) ? true : kClassD.equals(Reflection.d(String.class)) ? true : kClassD.equals(Reflection.d(Boolean[].class)) ? true : kClassD.equals(Reflection.d(Byte[].class)) ? true : kClassD.equals(Reflection.d(Integer[].class)) ? true : kClassD.equals(Reflection.d(Long[].class)) ? true : kClassD.equals(Reflection.d(Float[].class)) ? true : kClassD.equals(Reflection.d(Double[].class)) ? true : kClassD.equals(Reflection.d(String[].class)))) {
                    if (kClassD.equals(Reflection.d(boolean[].class))) {
                        obj = androidx.work.i.h((boolean[]) obj);
                    } else if (kClassD.equals(Reflection.d(byte[].class))) {
                        obj = androidx.work.i.i((byte[]) obj);
                    } else if (kClassD.equals(Reflection.d(int[].class))) {
                        obj = androidx.work.i.l((int[]) obj);
                    } else if (kClassD.equals(Reflection.d(long[].class))) {
                        obj = androidx.work.i.m((long[]) obj);
                    } else if (kClassD.equals(Reflection.d(float[].class))) {
                        obj = androidx.work.i.k((float[]) obj);
                    } else {
                        if (!kClassD.equals(Reflection.d(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + kClassD);
                        }
                        obj = androidx.work.i.j((double[]) obj);
                    }
                }
            }
            map.put(key, obj);
            return this;
        }

        @qd.l
        public final a c(@qd.l g data) {
            Intrinsics.p(data, "data");
            d(data.f65023a);
            return this;
        }

        @qd.l
        public final a d(@qd.l Map<String, ? extends Object> values) {
            Intrinsics.p(values, "values");
            for (Map.Entry<String, ? extends Object> entry : values.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @qd.l
        public final a e(@qd.l String key, boolean z10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Boolean.valueOf(z10));
            return this;
        }

        @qd.l
        public final a f(@qd.l String key, @qd.l boolean[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.h(value));
            return this;
        }

        @qd.l
        public final a g(@qd.l String key, byte b10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Byte.valueOf(b10));
            return this;
        }

        @qd.l
        public final a h(@qd.l String key, @qd.l byte[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.i(value));
            return this;
        }

        @qd.l
        public final a j(@qd.l String key, double d10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Double.valueOf(d10));
            return this;
        }

        @qd.l
        public final a k(@qd.l String key, @qd.l double[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.j(value));
            return this;
        }

        @qd.l
        public final a l(@qd.l String key, float f10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Float.valueOf(f10));
            return this;
        }

        @qd.l
        public final a m(@qd.l String key, @qd.l float[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.k(value));
            return this;
        }

        @qd.l
        public final a n(@qd.l String key, int i10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Integer.valueOf(i10));
            return this;
        }

        @qd.l
        public final a o(@qd.l String key, @qd.l int[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.l(value));
            return this;
        }

        @qd.l
        public final a p(@qd.l String key, long j10) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, Long.valueOf(j10));
            return this;
        }

        @qd.l
        public final a q(@qd.l String key, @qd.l long[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, androidx.work.i.m(value));
            return this;
        }

        @qd.l
        public final a r(@qd.l String key, @qd.m String str) {
            Intrinsics.p(key, "key");
            this.f65024a.put(key, str);
            return this;
        }

        @qd.l
        public final a s(@qd.l String key, @qd.l String[] value) {
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f65024a.put(key, value);
            return this;
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0014\u0010$\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0014\u0010%\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0014\u0010&\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001bR\u0014\u0010(\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001bR\u0014\u0010)\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001b¨\u0006*"}, d2 = {"Landroidx/work/g$b;", "", "<init>", "()V", "Landroidx/work/g;", "data", "", "e", "(Landroidx/work/g;)[B", "f", "bytes", "a", "([B)Landroidx/work/g;", "EMPTY", "Landroidx/work/g;", "", "MAX_DATA_BYTES", "I", "", "NULL_STRING_V1", "Ljava/lang/String;", "", "STREAM_MAGIC", "S", "STREAM_VERSION", "", "TYPE_BOOLEAN", "B", "TYPE_BOOLEAN_ARRAY", "TYPE_BYTE", "TYPE_BYTE_ARRAY", "TYPE_DOUBLE", "TYPE_DOUBLE_ARRAY", "TYPE_FLOAT", "TYPE_FLOAT_ARRAY", "TYPE_INTEGER", "TYPE_INTEGER_ARRAY", "TYPE_LONG", "TYPE_LONG_ARRAY", "TYPE_NULL", "TYPE_STRING", "TYPE_STRING_ARRAY", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nData_.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Data_.kt\nandroidx/work/Data$Companion\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,841:1\n32#2:842\n32#2:843\n32#2:845\n32#2:846\n1#3:844\n*S KotlinDebug\n*F\n+ 1 Data_.kt\nandroidx/work/Data$Companion\n*L\n599#1:842\n710#1:843\n814#1:845\n816#1:846\n*E\n"})
    public static final class b {
        private b() {
        }

        private static final boolean b(ByteArrayInputStream byteArrayInputStream) throws IOException {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b10 = (byte) (-21267);
            boolean z10 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b10) {
                z10 = true;
            }
            byteArrayInputStream.reset();
            return z10;
        }

        private static final void c(DataInputStream dataInputStream) throws IOException {
            short s10 = dataInputStream.readShort();
            if (s10 != -21521) {
                throw new IllegalStateException(android.support.v4.media.a.a("Magic number doesn't match: ", s10).toString());
            }
            short s11 = dataInputStream.readShort();
            if (s11 != 1) {
                throw new IllegalStateException(android.support.v4.media.a.a("Unsupported version number: ", s11).toString());
            }
        }

        private static final Object d(DataInputStream dataInputStream, byte b10) throws IOException {
            if (b10 == 0) {
                return null;
            }
            if (b10 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b10 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b10 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b10 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b10 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b10 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b10 == 7) {
                return dataInputStream.readUTF();
            }
            int i10 = 0;
            if (b10 == 8) {
                int i11 = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[i11];
                while (i10 < i11) {
                    boolArr[i10] = Boolean.valueOf(dataInputStream.readBoolean());
                    i10++;
                }
                return boolArr;
            }
            if (b10 == 9) {
                int i12 = dataInputStream.readInt();
                Byte[] bArr = new Byte[i12];
                while (i10 < i12) {
                    bArr[i10] = Byte.valueOf(dataInputStream.readByte());
                    i10++;
                }
                return bArr;
            }
            if (b10 == 10) {
                int i13 = dataInputStream.readInt();
                Integer[] numArr = new Integer[i13];
                while (i10 < i13) {
                    numArr[i10] = Integer.valueOf(dataInputStream.readInt());
                    i10++;
                }
                return numArr;
            }
            if (b10 == 11) {
                int i14 = dataInputStream.readInt();
                Long[] lArr = new Long[i14];
                while (i10 < i14) {
                    lArr[i10] = Long.valueOf(dataInputStream.readLong());
                    i10++;
                }
                return lArr;
            }
            if (b10 == 12) {
                int i15 = dataInputStream.readInt();
                Float[] fArr = new Float[i15];
                while (i10 < i15) {
                    fArr[i10] = Float.valueOf(dataInputStream.readFloat());
                    i10++;
                }
                return fArr;
            }
            if (b10 == 13) {
                int i16 = dataInputStream.readInt();
                Double[] dArr = new Double[i16];
                while (i10 < i16) {
                    dArr[i10] = Double.valueOf(dataInputStream.readDouble());
                    i10++;
                }
                return dArr;
            }
            if (b10 != 14) {
                throw new IllegalStateException(android.support.v4.media.a.a("Unsupported type ", b10));
            }
            int i17 = dataInputStream.readInt();
            String[] strArr = new String[i17];
            while (i10 < i17) {
                String utf = dataInputStream.readUTF();
                if (Intrinsics.g(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    utf = null;
                }
                strArr[i10] = utf;
                i10++;
            }
            return strArr;
        }

        private static final void g(DataOutputStream dataOutputStream, Object[] objArr) throws IOException {
            int i10;
            KClass kClassD = Reflection.d(objArr.getClass());
            if (kClassD.equals(Reflection.d(Boolean[].class))) {
                i10 = 8;
            } else if (kClassD.equals(Reflection.d(Byte[].class))) {
                i10 = 9;
            } else if (kClassD.equals(Reflection.d(Integer[].class))) {
                i10 = 10;
            } else if (kClassD.equals(Reflection.d(Long[].class))) {
                i10 = 11;
            } else if (kClassD.equals(Reflection.d(Float[].class))) {
                i10 = 12;
            } else if (kClassD.equals(Reflection.d(Double[].class))) {
                i10 = 13;
            } else {
                if (!kClassD.equals(Reflection.d(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + ((ClassReference) Reflection.d(objArr.getClass())).l());
                }
                i10 = 14;
            }
            dataOutputStream.writeByte(i10);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i10 == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i10 == 9) {
                    Byte b10 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b10 != null ? b10.byteValue() : (byte) 0);
                } else if (i10 == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i10 == 11) {
                    Long l10 = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l10 != null ? l10.longValue() : 0L);
                } else if (i10 == 12) {
                    Float f10 = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f10 != null ? f10.floatValue() : 0.0f);
                } else if (i10 == 13) {
                    Double d10 = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
                } else if (i10 == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void h(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + ((ClassReference) Reflection.d(obj.getClass())).V());
                }
                g(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void i(DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        @JvmStatic
        @qd.l
        @e3
        public final g a(@qd.l byte[] bytes) {
            Intrinsics.p(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return g.f65003c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                int i10 = 0;
                if (b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i11 = objectInputStream.readInt();
                        while (i10 < i11) {
                            String utf = objectInputStream.readUTF();
                            Intrinsics.o(utf, "readUTF()");
                            linkedHashMap.put(utf, objectInputStream.readObject());
                            i10++;
                        }
                        objectInputStream.close();
                    } finally {
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int i12 = dataInputStream.readInt();
                        while (i10 < i12) {
                            Object objD = d(dataInputStream, dataInputStream.readByte());
                            String key = dataInputStream.readUTF();
                            Intrinsics.o(key, "key");
                            linkedHashMap.put(key, objD);
                            i10++;
                        }
                        dataInputStream.close();
                    } finally {
                    }
                }
            } catch (IOException unused) {
                String unused2 = androidx.work.i.f65040a;
                d0.e().getClass();
            } catch (ClassNotFoundException unused3) {
                String unused4 = androidx.work.i.f65040a;
                d0.e().getClass();
            }
            return new g(linkedHashMap);
        }

        @JvmStatic
        @qd.l
        @Deprecated(message = "This is kept for testing migration", replaceWith = @ReplaceWith(expression = "toByteArrayInternalV1", imports = {}))
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final byte[] e(@qd.l g data) {
            Intrinsics.p(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeInt(data.v());
                        for (Map.Entry entry : data.f65023a.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            objectOutputStream.writeUTF(str);
                            objectOutputStream.writeObject(value);
                        }
                        Unit unit = Unit.f107790a;
                        objectOutputStream.close();
                        byteArrayOutputStream.close();
                        if (byteArrayOutputStream.size() > 10240) {
                            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.o(byteArray, "{\n                val st…ByteArray()\n            }");
                        return byteArray;
                    } finally {
                    }
                } finally {
                }
            } catch (IOException unused) {
                String unused2 = androidx.work.i.f65040a;
                d0.e().getClass();
                return new byte[0];
            }
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @e3
        public final byte[] f(@qd.l g data) {
            Intrinsics.p(data, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    i(dataOutputStream);
                    dataOutputStream.writeInt(data.v());
                    for (Map.Entry entry : data.f65023a.entrySet()) {
                        h(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    Intrinsics.o(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                } finally {
                }
            } catch (IOException unused) {
                String unused2 = androidx.work.i.f65040a;
                d0.e().getClass();
                return new byte[0];
            }
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function1<Integer, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65025b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.f65025b = obj;
        }

        public final Boolean d(int i10) {
            Object obj = ((Object[]) this.f65025b)[i10];
            if (obj != null) {
                return (Boolean) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Boolean, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<Integer, Byte> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65026b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj) {
            super(1);
            this.f65026b = obj;
        }

        public final Byte d(int i10) {
            Object obj = ((Object[]) this.f65026b)[i10];
            if (obj != null) {
                return (Byte) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Byte, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Byte invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class e extends Lambda implements Function1<Integer, Double> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65027b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj) {
            super(1);
            this.f65027b = obj;
        }

        public final Double d(int i10) {
            Object obj = ((Object[]) this.f65027b)[i10];
            if (obj != null) {
                return (Double) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Double, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Double invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class f extends Lambda implements Function1<Integer, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65028b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj) {
            super(1);
            this.f65028b = obj;
        }

        public final Float d(int i10) {
            Object obj = ((Object[]) this.f65028b)[i10];
            if (obj != null) {
                return (Float) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Float, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.work.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class C0643g extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65029b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0643g(Object obj) {
            super(1);
            this.f65029b = obj;
        }

        public final Integer d(int i10) {
            Object obj = ((Object[]) this.f65029b)[i10];
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Integer, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class h extends Lambda implements Function1<Integer, Long> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65030b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Object obj) {
            super(1);
            this.f65030b = obj;
        }

        public final Long d(int i10) {
            Object obj = ((Object[]) this.f65030b)[i10];
            if (obj != null) {
                return (Long) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Long, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;", "androidx/work/g$j"}, k = 3, mv = {1, 8, 0})
    public static final class i extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65031b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Object obj) {
            super(1);
            this.f65031b = obj;
        }

        public final String d(int i10) {
            Object obj = ((Object[]) this.f65031b)[i10];
            if (obj != null) {
                return (String) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.lang.String] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "TArray", "", "i", "d", "(I)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class j<T> extends Lambda implements Function1<Integer, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f65032b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Object obj) {
            super(1);
            this.f65032b = obj;
        }

        public final T d(int i10) {
            Object obj = ((Object[]) this.f65032b)[i10];
            Intrinsics.P();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            d(num.intValue());
            throw null;
        }
    }

    /* JADX INFO: compiled from: Data_.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "", "<name for destructuring parameter 0>", "", "d", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class k extends Lambda implements Function1<Map.Entry<? extends String, ? extends Object>, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f65033b = new k(1);

        k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry<String, ? extends Object> entry) {
            Intrinsics.p(entry, "<name for destructuring parameter 0>");
            String key = entry.getKey();
            Object value = entry.getValue();
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(key, " : ");
            if (value instanceof Object[]) {
                value = Arrays.toString((Object[]) value);
                Intrinsics.o(value, "toString(this)");
            }
            sbA.append(value);
            return sbA.toString();
        }
    }

    public g(@qd.l g other) {
        Intrinsics.p(other, "other");
        this.f65023a = new HashMap(other.f65023a);
    }

    @JvmStatic
    @qd.l
    @e3
    public static final g b(@qd.l byte[] bArr) {
        return f65002b.a(bArr);
    }

    private final <T> T p(String str, T t10) {
        this.f65023a.get(str);
        Intrinsics.P();
        throw null;
    }

    private final <T, TArray> TArray s(String str, Function2<? super Integer, ? super Function1<? super Integer, ? extends T>, ? extends TArray> function2) {
        Object[] objArr;
        Object obj = this.f65023a.get(str);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        Intrinsics.P();
        throw null;
    }

    @JvmStatic
    @qd.l
    @Deprecated(message = "This is kept for testing migration", replaceWith = @ReplaceWith(expression = "toByteArrayInternalV1", imports = {}))
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final byte[] x(@qd.l g gVar) {
        return f65002b.e(gVar);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @e3
    public static final byte[] y(@qd.l g gVar) {
        return f65002b.f(gVar);
    }

    public final boolean c(@qd.l String key, boolean z10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Boolean.valueOf(z10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Boolean) {
            objValueOf = obj;
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    @qd.m
    public final boolean[] d(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        c cVar = new c(obj);
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            zArr[i10] = cVar.invoke(Integer.valueOf(i10)).booleanValue();
        }
        return zArr;
    }

    public final byte e(@qd.l String key, byte b10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Byte.valueOf(b10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Byte) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).byteValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        boolean zG;
        if (this == obj) {
            return true;
        }
        if (obj == null || !g.class.equals(obj.getClass())) {
            return false;
        }
        g gVar = (g) obj;
        Set<String> setKeySet = this.f65023a.keySet();
        if (!Intrinsics.g(setKeySet, gVar.f65023a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f65023a.get(str);
            Object obj3 = gVar.f65023a.get(str);
            if (obj2 == null || obj3 == null) {
                zG = obj2 == obj3;
            } else if (obj2 instanceof Object[]) {
                zG = obj3 instanceof Object[] ? ArraysKt.g((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3);
            }
            if (!zG) {
                return false;
            }
        }
        return true;
    }

    @qd.m
    public final byte[] f(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        d dVar = new d(obj);
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = dVar.invoke(Integer.valueOf(i10)).byteValue();
        }
        return bArr;
    }

    public final double g(@qd.l String key, double d10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Double.valueOf(d10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Double) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).doubleValue();
    }

    @qd.m
    public final double[] h(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        e eVar = new e(obj);
        double[] dArr = new double[length];
        for (int i10 = 0; i10 < length; i10++) {
            dArr[i10] = eVar.invoke(Integer.valueOf(i10)).doubleValue();
        }
        return dArr;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<String, Object> entry : this.f65023a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final float i(@qd.l String key, float f10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Float.valueOf(f10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Float) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).floatValue();
    }

    @qd.m
    public final float[] j(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        f fVar = new f(obj);
        float[] fArr = new float[length];
        for (int i10 = 0; i10 < length; i10++) {
            fArr[i10] = fVar.invoke(Integer.valueOf(i10)).floatValue();
        }
        return fArr;
    }

    public final int k(@qd.l String key, int i10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Integer.valueOf(i10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Integer) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).intValue();
    }

    @qd.m
    public final int[] l(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        C0643g c0643g = new C0643g(obj);
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = c0643g.invoke(Integer.valueOf(i10)).intValue();
        }
        return iArr;
    }

    @qd.l
    public final Map<String, Object> m() {
        Map<String, Object> mapUnmodifiableMap = Collections.unmodifiableMap(this.f65023a);
        Intrinsics.o(mapUnmodifiableMap, "unmodifiableMap(values)");
        return mapUnmodifiableMap;
    }

    public final long n(@qd.l String key, long j10) {
        Intrinsics.p(key, "key");
        Object objValueOf = Long.valueOf(j10);
        Object obj = this.f65023a.get(key);
        if (obj instanceof Long) {
            objValueOf = obj;
        }
        return ((Number) objValueOf).longValue();
    }

    @qd.m
    public final long[] o(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        h hVar = new h(obj);
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = hVar.invoke(Integer.valueOf(i10)).longValue();
        }
        return jArr;
    }

    @qd.m
    public final String q(@qd.l String key) {
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @qd.m
    public final String[] r(@qd.l String key) {
        Object[] objArr;
        Intrinsics.p(key, "key");
        Object obj = this.f65023a.get(key);
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            return null;
        }
        int length = objArr.length;
        i iVar = new i(obj);
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = iVar.invoke(Integer.valueOf(i10));
        }
        return strArr;
    }

    public final <T> boolean t(String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public String toString() {
        String str = "Data {" + CollectionsKt.r3(this.f65023a.entrySet(), null, null, null, 0, null, k.f65033b, 31, null) + "}";
        Intrinsics.o(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public final <T> boolean u(@qd.l String key, @qd.l Class<T> klass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(klass, "klass");
        Object obj = this.f65023a.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @m1
    public final int v() {
        return this.f65023a.size();
    }

    @qd.l
    public final byte[] w() {
        return f65002b.f(this);
    }

    public g(@qd.l Map<String, ?> values) {
        Intrinsics.p(values, "values");
        this.f65023a = new HashMap(values);
    }
}
package androidx.compose.ui.text;

import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.a9;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.unit.c0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnnotatedString.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 L2\u00020\u0001:\u0005L?@B\u0013B)\b\u0000\u0012\u0016\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0002\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002¢\u0006\u0004\b\b\u0010\u000eB)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\b\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b+\u0010)J+\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010H\u0007¢\u0006\u0004\b-\u0010)J)\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b/\u0010)J\u001d\u00100\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020%2\b\u0010\u001d\u001a\u0004\u0018\u000102H\u0096\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:J1\u0010=\u001a\u00020\u00002\"\u0010<\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030;¢\u0006\u0004\b=\u0010>J7\u0010?\u001a\u00020\u00002(\u0010<\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u00020;¢\u0006\u0004\b?\u0010>R*\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010D\u001a\u0004\bE\u00108R(\u0010G\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bF\u0010CR(\u0010I\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010A\u001a\u0004\bH\u0010CR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010CR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010CR\u0014\u0010M\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u00106¨\u0006N"}, d2 = {"Landroidx/compose/ui/text/f;", "", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "", "text", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "Landroidx/compose/ui/text/z3;", "spanStyles", "Landroidx/compose/ui/text/u0;", "paragraphStyles", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "(Ljava/lang/String;Ljava/util/List;)V", "", "index", "", "c", "(I)C", "startIndex", "endIndex", "u", "(II)Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/t4;", "range", "v", "(J)Landroidx/compose/ui/text/f;", "other", "t", "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;", "tag", "start", "end", "l", "(Ljava/lang/String;II)Ljava/util/List;", "", "r", "(Ljava/lang/String;II)Z", "k", "(II)Ljava/util/List;", "Landroidx/compose/ui/text/x4;", "n", "Landroidx/compose/ui/text/y4;", "o", "Landroidx/compose/ui/text/c0;", "f", "q", "(II)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "p", "(Landroidx/compose/ui/text/f;)Z", "Lkotlin/Function1;", "transform", "s", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;", "b", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/lang/String;", "m", "j", "spanStylesOrNull", "h", "paragraphStylesOrNull", "i", "g", "e", "length", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n35#2,5:1623\n251#2,2:1640\n35#2,5:1642\n253#2:1647\n103#2:1648\n35#2,5:1649\n104#2:1654\n251#2,2:1655\n35#2,5:1657\n253#2:1662\n231#2,2:1663\n35#2,5:1665\n233#2:1670\n231#2,2:1671\n35#2,5:1673\n233#2:1678\n231#2,2:1679\n35#2,5:1681\n233#2:1686\n103#2:1687\n35#2,5:1688\n104#2:1693\n1056#3:1628\n366#4:1629\n70#4:1630\n118#5,4:1631\n118#5,4:1636\n1#6:1635\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n121#1:1623,5\n221#1:1640,2\n221#1:1642,5\n221#1:1647\n231#1:1648\n231#1:1649,5\n231#1:1654\n246#1:1655,2\n246#1:1657,5\n246#1:1662\n263#1:1663,2\n263#1:1665,5\n263#1:1670\n281#1:1671,2\n281#1:1673,5\n281#1:1678\n297#1:1679,2\n297#1:1681,5\n297#1:1686\n306#1:1687\n306#1:1688,5\n306#1:1693\n137#1:1628\n148#1:1629\n151#1:1630\n153#1:1631,4\n177#1:1636,4\n*E\n"})
public final class f implements CharSequence {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36336f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final List<e<? extends a>> f36338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f36339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final List<e<z3>> f36340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final List<e<u0>> f36341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final c f36335e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<f, ?> f36337g = n3.v1();

    /* JADX INFO: compiled from: AnnotatedString.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\b\u0002\u0003\u0004\u0005\u0006\u0007\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/f$a;", "", "Landroidx/compose/ui/text/f$d;", "Landroidx/compose/ui/text/p;", "Landroidx/compose/ui/text/c0;", "Landroidx/compose/ui/text/u0;", "Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/text/c4;", "Landroidx/compose/ui/text/x4;", "Landroidx/compose/ui/text/y4;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
    }

    /* JADX INFO: compiled from: AnnotatedString.kt */
    @Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002?;B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000bJ%\u0010\u001c\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0007¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\f2\u0006\u00102\u001a\u0002012\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b3\u00104J%\u00107\u001a\u00020\f2\u0006\u00106\u001a\u0002052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b7\u00108J%\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u0002092\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b;\u0010<J-\u0010?\u001a\u00020\f2\u0006\u0010:\u001a\u0002092\u0006\u0010>\u001a\u00020=2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\"¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00032\u0006\u0010:\u001a\u000209¢\u0006\u0004\bE\u0010FJD\u0010M\u001a\u00028\u0000\"\b\b\u0000\u0010H*\u00020G2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010:\u001a\u0002092\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00028\u00000I¢\u0006\u0002\bK¢\u0006\u0004\bM\u0010NJ@\u0010O\u001a\u00028\u0000\"\b\b\u0000\u0010H*\u00020G*\u00020J2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000I¢\u0006\u0002\bK¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\bU\u0010VJ\u0015\u0010Y\u001a\u00020\u00032\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\f¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u0003¢\u0006\u0004\b^\u0010\u0006J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010`J3\u0010d\u001a\u00020\f2\"\u0010c\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020b0a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020b0a0IH\u0000¢\u0006\u0004\bd\u0010eJ9\u0010g\u001a\u00020\f2(\u0010c\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020b0a\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020b0a0f0IH\u0000¢\u0006\u0004\bg\u0010eR\u0018\u0010\b\u001a\u00060hj\u0002`i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010jR\"\u0010n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020G0l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010mR\"\u0010o\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020b0l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010mR\u0014\u0010q\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010pR\u0011\u0010t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006u"}, d2 = {"Landroidx/compose/ui/text/f$b;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "", "capacity", "<init>", "(I)V", "", "text", "(Ljava/lang/String;)V", "Landroidx/compose/ui/text/f;", "(Landroidx/compose/ui/text/f;)V", "", "p", "", "char", "m", "(C)V", "", "k", "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f$b;", "start", "end", "l", "(Ljava/lang/CharSequence;II)Landroidx/compose/ui/text/f$b;", "j", "(C)Landroidx/compose/ui/text/f$b;", "n", "o", "(Landroidx/compose/ui/text/f;II)V", "Landroidx/compose/ui/text/z3;", "style", "g", "(Landroidx/compose/ui/text/z3;II)V", "Landroidx/compose/ui/text/u0;", "f", "(Landroidx/compose/ui/text/u0;II)V", "tag", "annotation", "e", "(Ljava/lang/String;Ljava/lang/String;II)V", "Landroidx/compose/ui/text/x4;", "ttsAnnotation", "h", "(Landroidx/compose/ui/text/x4;II)V", "Landroidx/compose/ui/text/y4;", "urlAnnotation", "i", "(Landroidx/compose/ui/text/y4;II)V", "Landroidx/compose/ui/text/c0$b;", "url", "d", "(Landroidx/compose/ui/text/c0$b;II)V", "Landroidx/compose/ui/text/c0$a;", "clickable", "c", "(Landroidx/compose/ui/text/c0$a;II)V", "Landroidx/compose/ui/text/p;", "bullet", "a", "(Landroidx/compose/ui/text/p;II)V", "Landroidx/compose/ui/unit/a0;", "indentation", "b", "(Landroidx/compose/ui/text/p;JII)V", "z", "(Landroidx/compose/ui/text/z3;)I", "y", "(Landroidx/compose/ui/text/u0;)I", "v", "(Landroidx/compose/ui/text/p;)I", "", "R", "Lkotlin/Function1;", "Landroidx/compose/ui/text/f$b$a;", "Lkotlin/ExtensionFunctionType;", "block", "D", "(JLandroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "F", "(Landroidx/compose/ui/text/f$b$a;Landroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "x", "(Ljava/lang/String;Ljava/lang/String;)I", "A", "(Landroidx/compose/ui/text/x4;)I", "B", "(Landroidx/compose/ui/text/y4;)I", "Landroidx/compose/ui/text/c0;", "link", "w", "(Landroidx/compose/ui/text/c0;)I", "t", "()V", "index", "u", "C", "()Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "transform", "s", "(Lkotlin/jvm/functions/Function1;)V", "", "q", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "", "Landroidx/compose/ui/text/f$b$b;", "Ljava/util/List;", "styleStack", "annotations", "Landroidx/compose/ui/text/f$b$a;", "bulletScope", "r", "()I", "length", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1622:1\n35#2,5:1623\n35#2,5:1628\n151#2,2:1645\n35#2,5:1647\n153#2:1652\n530#2,2:1653\n35#2,3:1655\n532#2:1658\n151#2,2:1659\n35#2,5:1661\n153#2:1666\n533#2,2:1667\n39#2:1669\n535#2:1670\n81#3,4:1633\n81#3,4:1637\n81#3,4:1641\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n*L\n544#1:1623,5\n563#1:1628,5\n1003#1:1645,2\n1003#1:1647,5\n1003#1:1652\n1020#1:1653,2\n1020#1:1655,3\n1020#1:1658\n1021#1:1659,2\n1021#1:1661,5\n1021#1:1666\n1020#1:1667,2\n1020#1:1669\n1020#1:1670\n833#1:1633,4\n974#1:1637,4\n991#1:1641,4\n*E\n"})
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f36342e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final StringBuilder f36343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<C0280b<? extends Object>> f36344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<C0280b<? extends a>> f36345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final a f36346d;

        /* JADX INFO: compiled from: AnnotatedString.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR,\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/f$b$a;", "", "Landroidx/compose/ui/text/f$b;", "builder", "<init>", "(Landroidx/compose/ui/text/f$b;)V", "a", "Landroidx/compose/ui/text/f$b;", "()Landroidx/compose/ui/text/f$b;", "", "Lkotlin/Pair;", "Landroidx/compose/ui/unit/a0;", "Landroidx/compose/ui/text/p;", "b", "Ljava/util/List;", "()Ljava/util/List;", "bulletListSettingStack", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 0)
        public static final class a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f36347c = 8;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final b f36348a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final List<Pair<androidx.compose.ui.unit.a0, p>> f36349b = new ArrayList();

            public a(@qd.l b bVar) {
                this.f36348a = bVar;
            }

            @qd.l
            public final b a() {
                return this.f36348a;
            }

            @qd.l
            public final List<Pair<androidx.compose.ui.unit.a0, p>> b() {
                return this.f36349b;
            }
        }

        public b() {
            this(0, 1, null);
        }

        public static Object E(b bVar, long j10, p pVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                p.f36884h.getClass();
                j10 = p.f36886j;
            }
            if ((i10 & 2) != 0) {
                p.f36884h.getClass();
                pVar = p.f36889m;
            }
            return bVar.D(j10, pVar, function1);
        }

        public static /* synthetic */ Object G(b bVar, a aVar, p pVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                pVar = null;
            }
            return bVar.F(aVar, pVar, function1);
        }

        public final int A(@qd.l x4 x4Var) {
            C0280b<? extends a> c0280b = new C0280b<>(x4Var, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        @x
        @Deprecated(message = "Use LinkAnnotation API for links instead", replaceWith = @ReplaceWith(expression = "pushLink(, start, end)", imports = {}))
        public final int B(@qd.l y4 y4Var) {
            C0280b<? extends a> c0280b = new C0280b<>(y4Var, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        @qd.l
        public final f C() {
            String string = this.f36343a.toString();
            List<C0280b<? extends a>> list = this.f36345c;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(list.get(i10).l(this.f36343a.length()));
            }
            return new f(string, arrayList);
        }

        @qd.l
        public final <R> R D(long j10, @qd.l p pVar, @qd.l Function1<? super a, ? extends R> function1) {
            long j11;
            long jV;
            Pair pair = (Pair) CollectionsKt.A3(this.f36346d.b());
            if (pair != null) {
                long jW = ((androidx.compose.ui.unit.a0) pair.e()).w();
                if (!androidx.compose.ui.unit.c0.g(androidx.compose.ui.unit.a0.m(jW), androidx.compose.ui.unit.a0.m(j10))) {
                    z0.a.g("Indentation unit types of nested bullet lists must match. Current " + ((Object) androidx.compose.ui.unit.a0.u(jW)) + " and previous is " + ((Object) androidx.compose.ui.unit.a0.u(j10)));
                }
                long jM = androidx.compose.ui.unit.a0.m(j10);
                c0.a aVar = androidx.compose.ui.unit.c0.f37207b;
                if (androidx.compose.foundation.internal.d.a(aVar, jM)) {
                    jV = androidx.compose.ui.unit.b0.v(4294967296L, androidx.compose.ui.unit.a0.n(jW) + androidx.compose.ui.unit.a0.n(j10));
                } else {
                    aVar.getClass();
                    if (androidx.compose.ui.unit.c0.g(jM, androidx.compose.ui.unit.c0.f37210e)) {
                        jV = androidx.compose.ui.unit.b0.v(8589934592L, androidx.compose.ui.unit.a0.n(jW) + androidx.compose.ui.unit.a0.n(j10));
                    } else {
                        jV = j10;
                    }
                }
                j11 = jV;
            } else {
                j11 = j10;
            }
            int iY = y(new u0(0, 0, 0L, new androidx.compose.ui.text.style.w(j11, j11, null), (y0) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 503, (DefaultConstructorMarker) null));
            this.f36346d.b().add(new Pair<>(androidx.compose.ui.unit.a0.c(j11), pVar));
            try {
                return function1.invoke(this.f36346d);
            } finally {
                if (!this.f36346d.b().isEmpty()) {
                    this.f36346d.b().remove(CollectionsKt.L(this.f36346d.b()));
                }
                u(iY);
            }
        }

        @qd.l
        public final <R> R F(@qd.l a aVar, @qd.m p pVar, @qd.l Function1<? super b, ? extends R> function1) {
            long jW;
            p pVar2;
            Pair pair = (Pair) CollectionsKt.A3(aVar.b());
            if (pair != null) {
                jW = ((androidx.compose.ui.unit.a0) pair.e()).w();
            } else {
                p.f36884h.getClass();
                jW = p.f36886j;
            }
            long j10 = jW;
            if (pVar != null) {
                pVar2 = pVar;
            } else if (pair == null || (pVar2 = (p) pair.f()) == null) {
                p.f36884h.getClass();
                pVar2 = p.f36889m;
            }
            int iY = aVar.a().y(new u0(0, 0, 0L, new androidx.compose.ui.text.style.w(j10, j10, null), (y0) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 503, (DefaultConstructorMarker) null));
            int iV = aVar.a().v(pVar2);
            try {
                return function1.invoke(aVar.a());
            } finally {
                aVar.a().u(iV);
                aVar.a().u(iY);
            }
        }

        public final void a(@qd.l p pVar, int i10, int i11) {
            this.f36345c.add(new C0280b<>(pVar, i10, i11, null, 8, null));
        }

        @Override // java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
            k(charSequence);
            return this;
        }

        public final void b(@qd.l p pVar, long j10, int i10, int i11) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            this.f36345c.add(new C0280b<>(new u0(0, 0, 0L, new androidx.compose.ui.text.style.w(j10, j10, defaultConstructorMarker), (y0) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 503, (DefaultConstructorMarker) null), i10, i11, null, 8, defaultConstructorMarker));
            this.f36345c.add(new C0280b<>(pVar, i10, i11, null, 8, null));
        }

        public final void c(@qd.l c0.a aVar, int i10, int i11) {
            this.f36345c.add(new C0280b<>(aVar, i10, i11, null, 8, null));
        }

        public final void d(@qd.l c0.b bVar, int i10, int i11) {
            this.f36345c.add(new C0280b<>(bVar, i10, i11, null, 8, null));
        }

        public final void e(@qd.l String str, @qd.l String str2, int i10, int i11) {
            this.f36345c.add(new C0280b<>(c4.a(str2), i10, i11, str));
        }

        public final void f(@qd.l u0 u0Var, int i10, int i11) {
            this.f36345c.add(new C0280b<>(u0Var, i10, i11, null, 8, null));
        }

        public final void g(@qd.l z3 z3Var, int i10, int i11) {
            this.f36345c.add(new C0280b<>(z3Var, i10, i11, null, 8, null));
        }

        public final void h(@qd.l x4 x4Var, int i10, int i11) {
            this.f36345c.add(new C0280b<>(x4Var, i10, i11, null, 8, null));
        }

        @x
        @Deprecated(message = "Use LinkAnnotation API for links instead", replaceWith = @ReplaceWith(expression = "addLink(, start, end)", imports = {}))
        public final void i(@qd.l y4 y4Var, int i10, int i11) {
            this.f36345c.add(new C0280b<>(y4Var, i10, i11, null, 8, null));
        }

        @qd.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b m(char c10) {
            this.f36343a.append(c10);
            return this;
        }

        @qd.l
        public b k(@qd.m CharSequence charSequence) {
            if (charSequence instanceof f) {
                n((f) charSequence);
                return this;
            }
            this.f36343a.append(charSequence);
            return this;
        }

        @qd.l
        public b l(@qd.m CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof f) {
                o((f) charSequence, i10, i11);
                return this;
            }
            this.f36343a.append(charSequence, i10, i11);
            return this;
        }

        public final void n(@qd.l f fVar) {
            int length = this.f36343a.length();
            this.f36343a.append(fVar.m());
            List<e<? extends a>> listD = fVar.d();
            if (listD != null) {
                int size = listD.size();
                for (int i10 = 0; i10 < size; i10++) {
                    e<? extends a> eVar = listD.get(i10);
                    this.f36345c.add(new C0280b<>(eVar.h(), eVar.i() + length, eVar.g() + length, eVar.j()));
                }
            }
        }

        public final void o(@qd.l f fVar, int i10, int i11) {
            int length = this.f36343a.length();
            this.f36343a.append((CharSequence) fVar.m(), i10, i11);
            List listX = l.x(fVar, i10, i11, null, 4, null);
            if (listX != null) {
                int size = listX.size();
                for (int i12 = 0; i12 < size; i12++) {
                    e eVar = (e) listX.get(i12);
                    this.f36345c.add(new C0280b<>(eVar.h(), eVar.i() + length, eVar.g() + length, eVar.j()));
                }
            }
        }

        public final void p(@qd.l String str) {
            this.f36343a.append(str);
        }

        public final void q(@qd.l Function1<? super e<? extends a>, ? extends List<? extends e<? extends a>>> function1) {
            List<C0280b<? extends a>> list = this.f36345c;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                List<? extends e<? extends a>> listInvoke = function1.invoke(C0280b.n(list.get(i10), 0, 1, null));
                ArrayList arrayList2 = new ArrayList(listInvoke.size());
                int size2 = listInvoke.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayList2.add(C0280b.f36350e.a(listInvoke.get(i11)));
                }
                CollectionsKt.s0(arrayList, arrayList2);
            }
            this.f36345c.clear();
            this.f36345c.addAll(arrayList);
        }

        public final int r() {
            return this.f36343a.length();
        }

        public final void s(@qd.l Function1<? super e<? extends a>, ? extends e<? extends a>> function1) {
            int size = this.f36345c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f36345c.set(i10, C0280b.f36350e.a(function1.invoke(C0280b.n(this.f36345c.get(i10), 0, 1, null))));
            }
        }

        public final void t() {
            if (this.f36344b.isEmpty()) {
                z0.a.g("Nothing to pop.");
            }
            this.f36344b.remove(r0.size() - 1).k(this.f36343a.length());
        }

        public final void u(int i10) {
            if (!(i10 < this.f36344b.size())) {
                z0.a.g(i10 + " should be less than " + this.f36344b.size());
            }
            while (this.f36344b.size() - 1 >= i10) {
                t();
            }
        }

        public final int v(@qd.l p pVar) {
            C0280b<? extends a> c0280b = new C0280b<>(pVar, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        public final int w(@qd.l c0 c0Var) {
            C0280b<? extends a> c0280b = new C0280b<>(c0Var, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        public final int x(@qd.l String str, @qd.l String str2) {
            C0280b<? extends a> c0280b = new C0280b<>(c4.a(str2), this.f36343a.length(), 0, str, 4, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        public final int y(@qd.l u0 u0Var) {
            C0280b<? extends a> c0280b = new C0280b<>(u0Var, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        public final int z(@qd.l z3 z3Var) {
            C0280b<? extends a> c0280b = new C0280b<>(z3Var, this.f36343a.length(), 0, null, 12, null);
            this.f36344b.add(c0280b);
            this.f36345c.add(c0280b);
            return this.f36344b.size() - 1;
        }

        public b(int i10) {
            this.f36343a = new StringBuilder(i10);
            this.f36344b = new ArrayList();
            this.f36345c = new ArrayList();
            this.f36346d = new a(this);
        }

        @Override // java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i10, int i11) {
            l(charSequence, i10, i11);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) {
            this.f36343a.append(c10);
            return this;
        }

        /* JADX INFO: renamed from: androidx.compose.ui.text.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnnotatedString.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u0000 \u001b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0014B+\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00102\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ>\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0017J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b&\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010%\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010*\u001a\u0004\b+\u0010\u001a¨\u0006,"}, d2 = {"Landroidx/compose/ui/text/f$b$b;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "defaultEnd", "Landroidx/compose/ui/text/f$e;", "l", "(I)Landroidx/compose/ui/text/f$e;", "R", "Lkotlin/Function1;", "transform", "m", "(Lkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/text/f$e;", "a", "()Ljava/lang/Object;", "b", "()I", "c", "d", "()Ljava/lang/String;", "e", "(Ljava/lang/Object;IILjava/lang/String;)Landroidx/compose/ui/text/f$b$b;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "h", "I", "i", "g", "k", "(I)V", "Ljava/lang/String;", "j", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder$MutableRange\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1622:1\n81#2,4:1623\n81#2,4:1627\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder$MutableRange\n*L\n418#1:1623,4\n429#1:1627,4\n*E\n"})
        private static final class C0280b<T> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @qd.l
            public static final a f36350e = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final T f36351a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f36352b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f36353c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.l
            private final String f36354d;

            /* JADX INFO: renamed from: androidx.compose.ui.text.f$b$b$a */
            /* JADX INFO: compiled from: AnnotatedString.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/f$b$b$a;", "", "<init>", "()V", "T", "Landroidx/compose/ui/text/f$e;", "range", "Landroidx/compose/ui/text/f$b$b;", "a", "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$b$b;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class a {
                private a() {
                }

                @qd.l
                public final <T> C0280b<T> a(@qd.l e<T> eVar) {
                    return new C0280b<>(eVar.h(), eVar.i(), eVar.g(), eVar.j());
                }

                public a(DefaultConstructorMarker defaultConstructorMarker) {
                }
            }

            public C0280b(T t10, int i10, int i11, @qd.l String str) {
                this.f36351a = t10;
                this.f36352b = i10;
                this.f36353c = i11;
                this.f36354d = str;
            }

            public static C0280b f(C0280b c0280b, Object obj, int i10, int i11, String str, int i12, Object obj2) {
                if ((i12 & 1) != 0) {
                    obj = c0280b.f36351a;
                }
                if ((i12 & 2) != 0) {
                    i10 = c0280b.f36352b;
                }
                if ((i12 & 4) != 0) {
                    i11 = c0280b.f36353c;
                }
                if ((i12 & 8) != 0) {
                    str = c0280b.f36354d;
                }
                c0280b.getClass();
                return new C0280b(obj, i10, i11, str);
            }

            public static /* synthetic */ e n(C0280b c0280b, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return c0280b.l(i10);
            }

            public static /* synthetic */ e o(C0280b c0280b, Function1 function1, int i10, int i11, Object obj) {
                if ((i11 & 2) != 0) {
                    i10 = Integer.MIN_VALUE;
                }
                return c0280b.m(function1, i10);
            }

            public final T a() {
                return this.f36351a;
            }

            public final int b() {
                return this.f36352b;
            }

            public final int c() {
                return this.f36353c;
            }

            @qd.l
            public final String d() {
                return this.f36354d;
            }

            @qd.l
            public final C0280b<T> e(T t10, int i10, int i11, @qd.l String str) {
                return new C0280b<>(t10, i10, i11, str);
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0280b)) {
                    return false;
                }
                C0280b c0280b = (C0280b) obj;
                return Intrinsics.g(this.f36351a, c0280b.f36351a) && this.f36352b == c0280b.f36352b && this.f36353c == c0280b.f36353c && Intrinsics.g(this.f36354d, c0280b.f36354d);
            }

            public final int g() {
                return this.f36353c;
            }

            public final T h() {
                return this.f36351a;
            }

            public int hashCode() {
                T t10 = this.f36351a;
                return this.f36354d.hashCode() + androidx.compose.animation.core.r1.a(this.f36353c, androidx.compose.animation.core.r1.a(this.f36352b, (t10 == null ? 0 : t10.hashCode()) * 31, 31), 31);
            }

            public final int i() {
                return this.f36352b;
            }

            @qd.l
            public final String j() {
                return this.f36354d;
            }

            public final void k(int i10) {
                this.f36353c = i10;
            }

            @qd.l
            public final e<T> l(int i10) {
                int i11 = this.f36353c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    z0.a.g("Item.end should be set first");
                }
                return new e<>(this.f36351a, this.f36352b, i10, this.f36354d);
            }

            @qd.l
            public final <R> e<R> m(@qd.l Function1<? super T, ? extends R> function1, int i10) {
                int i11 = this.f36353c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    z0.a.g("Item.end should be set first");
                }
                return new e<>(function1.invoke(this.f36351a), this.f36352b, i10, this.f36354d);
            }

            @qd.l
            public String toString() {
                StringBuilder sb2 = new StringBuilder("MutableRange(item=");
                sb2.append(this.f36351a);
                sb2.append(", start=");
                sb2.append(this.f36352b);
                sb2.append(", end=");
                sb2.append(this.f36353c);
                sb2.append(", tag=");
                return bc.a(sb2, this.f36354d, ')');
            }

            public /* synthetic */ C0280b(Object obj, int i10, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i10, (i12 & 4) != 0 ? Integer.MIN_VALUE : i11, (i12 & 8) != 0 ? "" : str);
            }
        }

        public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public b(@qd.l String str) {
            this(0, 1, null);
            p(str);
        }

        public b(@qd.l f fVar) {
            this(0, 1, null);
            n(fVar);
        }
    }

    /* JADX INFO: compiled from: AnnotatedString.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/f$c;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/f;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<f, ?> a() {
            return f.f36337g;
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AnnotatedString.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/f$d;", "Landroidx/compose/ui/text/f$a;", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class d implements a {
    }

    /* JADX INFO: renamed from: androidx.compose.ui.text.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n1#1,102:1\n137#2:103\n*E\n"})
    public static final class C0281f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(((e) t10).i()), Integer.valueOf(((e) t11).i()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.m List<? extends e<? extends a>> list, @qd.l String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f36338a = list;
        this.f36339b = str;
        if (list != 0) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                e<z3> eVar = (e) list.get(i10);
                if (eVar.h() instanceof z3) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(eVar);
                } else if (eVar.h() instanceof u0) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(eVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f36340c = arrayList;
        this.f36341d = arrayList2;
        List listZ5 = arrayList2 != null ? CollectionsKt.z5(arrayList2, new C0281f()) : null;
        List list2 = listZ5;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        androidx.collection.y1 y1VarJ = androidx.collection.n0.j(((e) CollectionsKt.G2(listZ5)).g());
        int size2 = listZ5.size();
        for (int i11 = 1; i11 < size2; i11++) {
            e eVar2 = (e) listZ5.get(i11);
            while (true) {
                if (y1VarJ.f6066b == 0) {
                    break;
                }
                int iV = y1VarJ.V();
                if (eVar2.i() >= iV) {
                    y1VarJ.s0(y1VarJ.f6066b - 1);
                } else if (!(eVar2.g() <= iV)) {
                    z0.a.e("Paragraph overlap not allowed, end " + eVar2.g() + " should be less than or equal to " + iV);
                }
            }
            y1VarJ.b0(eVar2.g());
        }
    }

    @qd.l
    public final f b(@qd.l Function1<? super e<? extends a>, ? extends List<? extends e<? extends a>>> function1) {
        b bVar = new b(this);
        bVar.q(function1);
        return bVar.C();
    }

    public char c(int i10) {
        return this.f36339b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f36339b.charAt(i10);
    }

    @qd.m
    public final List<e<? extends a>> d() {
        return this.f36338a;
    }

    public int e() {
        return this.f36339b.length();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.g(this.f36339b, fVar.f36339b) && Intrinsics.g(this.f36338a, fVar.f36338a);
    }

    @qd.l
    public final List<e<c0>> f(int i10, int i11) {
        List arrayList;
        List<e<? extends a>> list = this.f36338a;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                e<? extends a> eVar = list.get(i12);
                e<? extends a> eVar2 = eVar;
                if ((eVar2.h() instanceof c0) && l.z(i10, i11, eVar2.i(), eVar2.g())) {
                    arrayList.add(eVar);
                }
            }
        } else {
            arrayList = EmptyList.f107855a;
        }
        Intrinsics.n(arrayList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return arrayList;
    }

    @qd.l
    public final List<e<u0>> g() {
        List<e<u0>> list = this.f36341d;
        return list == null ? EmptyList.f107855a : list;
    }

    @qd.m
    public final List<e<u0>> h() {
        return this.f36341d;
    }

    public int hashCode() {
        int iHashCode = this.f36339b.hashCode() * 31;
        List<e<? extends a>> list = this.f36338a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @qd.l
    public final List<e<z3>> i() {
        List<e<z3>> list = this.f36340c;
        return list == null ? EmptyList.f107855a : list;
    }

    @qd.m
    public final List<e<z3>> j() {
        return this.f36340c;
    }

    @qd.l
    public final List<e<String>> k(int i10, int i11) {
        List<e<? extends a>> list = this.f36338a;
        if (list == null) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            e<? extends a> eVar = list.get(i12);
            if ((eVar.h() instanceof c4) && l.z(i10, i11, eVar.i(), eVar.g())) {
                arrayList.add(d4.a(eVar));
            }
        }
        return arrayList;
    }

    @qd.l
    public final List<e<String>> l(@qd.l String str, int i10, int i11) {
        List<e<? extends a>> list = this.f36338a;
        if (list == null) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            e<? extends a> eVar = list.get(i12);
            if ((eVar.h() instanceof c4) && Intrinsics.g(str, eVar.j()) && l.z(i10, i11, eVar.i(), eVar.g())) {
                arrayList.add(d4.a(eVar));
            }
        }
        return arrayList;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f36339b.length();
    }

    @qd.l
    public final String m() {
        return this.f36339b;
    }

    @qd.l
    public final List<e<x4>> n(int i10, int i11) {
        List arrayList;
        List<e<? extends a>> list = this.f36338a;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                e<? extends a> eVar = list.get(i12);
                e<? extends a> eVar2 = eVar;
                if ((eVar2.h() instanceof x4) && l.z(i10, i11, eVar2.i(), eVar2.g())) {
                    arrayList.add(eVar);
                }
            }
        } else {
            arrayList = EmptyList.f107855a;
        }
        Intrinsics.n(arrayList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return arrayList;
    }

    @x
    @Deprecated(message = "Use LinkAnnotation API instead", replaceWith = @ReplaceWith(expression = "getLinkAnnotations(start, end)", imports = {}))
    @qd.l
    public final List<e<y4>> o(int i10, int i11) {
        List arrayList;
        List<e<? extends a>> list = this.f36338a;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                e<? extends a> eVar = list.get(i12);
                e<? extends a> eVar2 = eVar;
                if ((eVar2.h() instanceof y4) && l.z(i10, i11, eVar2.i(), eVar2.g())) {
                    arrayList.add(eVar);
                }
            }
        } else {
            arrayList = EmptyList.f107855a;
        }
        Intrinsics.n(arrayList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return arrayList;
    }

    public final boolean p(@qd.l f fVar) {
        return Intrinsics.g(this.f36338a, fVar.f36338a);
    }

    public final boolean q(int i10, int i11) {
        List<e<? extends a>> list = this.f36338a;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                e<? extends a> eVar = list.get(i12);
                if ((eVar.h() instanceof c0) && l.z(i10, i11, eVar.i(), eVar.g())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean r(@qd.l String str, int i10, int i11) {
        List<e<? extends a>> list = this.f36338a;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                e<? extends a> eVar = list.get(i12);
                if ((eVar.h() instanceof c4) && Intrinsics.g(str, eVar.j()) && l.z(i10, i11, eVar.i(), eVar.g())) {
                    return true;
                }
            }
        }
        return false;
    }

    @qd.l
    public final f s(@qd.l Function1<? super e<? extends a>, ? extends e<? extends a>> function1) {
        b bVar = new b(this);
        bVar.s(function1);
        return bVar.C();
    }

    @a9
    @qd.l
    public final f t(@qd.l f fVar) {
        b bVar = new b(this);
        bVar.n(fVar);
        return bVar.C();
    }

    @Override // java.lang.CharSequence
    @qd.l
    public String toString() {
        return this.f36339b;
    }

    @Override // java.lang.CharSequence
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public f subSequence(int i10, int i11) {
        if (!(i10 <= i11)) {
            z0.a.e("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        if (i10 == 0 && i11 == this.f36339b.length()) {
            return this;
        }
        String strSubstring = this.f36339b.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return new f((List<? extends e<? extends a>>) l.v(this.f36338a, i10, i11), strSubstring);
    }

    @qd.l
    public final f v(long j10) {
        return subSequence(t4.l(j10), t4.k(j10));
    }

    /* JADX INFO: compiled from: AnnotatedString.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/f$e;", "T", "", "item", "", "start", "end", "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "(Ljava/lang/Object;II)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "d", "()Ljava/lang/String;", "e", "(Ljava/lang/Object;IILjava/lang/String;)Landroidx/compose/ui/text/f$e;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "h", "I", "i", "g", "Ljava/lang/String;", "j", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Range\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1622:1\n118#2,4:1623\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Range\n*L\n387#1:1623,4\n*E\n"})
    public static final class e<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f36355e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f36356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f36357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f36358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final String f36359d;

        public e(T t10, int i10, int i11, @qd.l String str) {
            this.f36356a = t10;
            this.f36357b = i10;
            this.f36358c = i11;
            this.f36359d = str;
            if (i10 <= i11) {
                return;
            }
            z0.a.e("Reversed range is not supported");
        }

        public static e f(e eVar, Object obj, int i10, int i11, String str, int i12, Object obj2) {
            if ((i12 & 1) != 0) {
                obj = eVar.f36356a;
            }
            if ((i12 & 2) != 0) {
                i10 = eVar.f36357b;
            }
            if ((i12 & 4) != 0) {
                i11 = eVar.f36358c;
            }
            if ((i12 & 8) != 0) {
                str = eVar.f36359d;
            }
            eVar.getClass();
            return new e(obj, i10, i11, str);
        }

        public final T a() {
            return this.f36356a;
        }

        public final int b() {
            return this.f36357b;
        }

        public final int c() {
            return this.f36358c;
        }

        @qd.l
        public final String d() {
            return this.f36359d;
        }

        @qd.l
        public final e<T> e(T t10, int i10, int i11, @qd.l String str) {
            return new e<>(t10, i10, i11, str);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.g(this.f36356a, eVar.f36356a) && this.f36357b == eVar.f36357b && this.f36358c == eVar.f36358c && Intrinsics.g(this.f36359d, eVar.f36359d);
        }

        public final int g() {
            return this.f36358c;
        }

        public final T h() {
            return this.f36356a;
        }

        public int hashCode() {
            T t10 = this.f36356a;
            return this.f36359d.hashCode() + androidx.compose.animation.core.r1.a(this.f36358c, androidx.compose.animation.core.r1.a(this.f36357b, (t10 == null ? 0 : t10.hashCode()) * 31, 31), 31);
        }

        public final int i() {
            return this.f36357b;
        }

        @qd.l
        public final String j() {
            return this.f36359d;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Range(item=");
            sb2.append(this.f36356a);
            sb2.append(", start=");
            sb2.append(this.f36357b);
            sb2.append(", end=");
            sb2.append(this.f36358c);
            sb2.append(", tag=");
            return bc.a(sb2, this.f36359d, ')');
        }

        public e(T t10, int i10, int i11) {
            this(t10, i10, i11, "");
        }
    }

    public f(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (List<? extends e<? extends a>>) ((i10 & 2) != 0 ? EmptyList.f107855a : list));
    }

    public f(String str, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? EmptyList.f107855a : list, (i10 & 4) != 0 ? EmptyList.f107855a : list2);
    }

    public f(@qd.l String str, @qd.l List<e<z3>> list, @qd.l List<e<u0>> list2) {
        this((List<? extends e<? extends a>>) l.p(list, list2), str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(@qd.l String str, @qd.l List<? extends e<? extends a>> list) {
        List<? extends e<? extends a>> list2 = list;
        this(list2.isEmpty() ? null : list2, str);
    }
}
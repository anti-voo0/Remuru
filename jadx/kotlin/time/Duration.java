package kotlin.time;

import androidx.collection.n3;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.comparisons.ComparisonsKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.6")
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b+\b\u0087@\u0018\u0000 |2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001}B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\bJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\bJ\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\bJ\u0018\u0010&\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u009d\u0001\u00102\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2u\u00101\u001aq\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(0\u0012\u0004\u0012\u00028\u00000)H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b2\u00103J\u0088\u0001\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2`\u00101\u001a\\\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(0\u0012\u0004\u0012\u00028\u000004H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b5\u00106Js\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2K\u00101\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(0\u0012\u0004\u0012\u00028\u000007H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b(\u00108J^\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010(26\u00101\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(0\u0012\u0004\u0012\u00028\u000009H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b>\u0010!J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ?\u0010K\u001a\u00020J*\u00060Dj\u0002`E2\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020A2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010M\u001a\u00020\u0013¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020A¢\u0006\u0004\bP\u0010CJ\u0010\u0010Q\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\bQ\u0010RJ\u001a\u0010T\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010SHÖ\u0003¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010\tR\u0014\u0010X\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0005R\u0015\u0010[\u001a\u00020\u00138Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0011\u0010`\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b_\u0010\u0005R\u001a\u0010d\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bb\u0010c\u001a\u0004\ba\u0010ZR\u001a\u0010g\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bf\u0010c\u001a\u0004\be\u0010ZR\u001a\u0010j\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bi\u0010c\u001a\u0004\bh\u0010ZR\u001a\u0010m\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bl\u0010c\u001a\u0004\bk\u0010ZR\u0011\u0010o\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bn\u0010\u0005R\u0011\u0010q\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bp\u0010\u0005R\u0011\u0010s\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\br\u0010\u0005R\u0011\u0010u\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bt\u0010\u0005R\u0011\u0010w\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bv\u0010\u0005R\u0011\u0010y\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bx\u0010\u0005R\u0011\u0010{\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bz\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006~"}, d2 = {"Lkotlin/time/Duration;", "", "", "rawValue", "i", "(J)J", "", "K", "(J)Z", "J", "g0", "other", "P", "(JJ)J", "thisMillis", "otherNanos", "d", "(JJJ)J", "O", "", "scale", "R", "(JI)J", "", "Q", "(JD)J", "l", "k", "j", "(JJ)D", "Lkotlin/time/DurationUnit;", "unit", "f0", "(JLkotlin/time/DurationUnit;)J", "M", "N", "L", "I", "h", "(JJ)I", "T", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "days", "hours", "minutes", "seconds", "nanoseconds", "action", "V", "(JLkotlin/jvm/functions/Function5;)Ljava/lang/Object;", "Lkotlin/Function4;", "U", "(JLkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "Lkotlin/Function3;", "(JLkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "Lkotlin/Function2;", "S", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "W", "(JLkotlin/time/DurationUnit;)D", "Z", "X", "(JLkotlin/time/DurationUnit;)I", "", "b0", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "e", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "decimals", "c0", "(JLkotlin/time/DurationUnit;I)Ljava/lang/String;", "Y", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "a", "G", "value", "F", "(J)I", "unitDiscriminator", "E", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "o", "absoluteValue", "q", "p", "()V", "hoursComponent", "z", "y", "minutesComponent", "D", "C", "secondsComponent", "B", "A", "nanosecondsComponent", "r", "inWholeDays", "s", "inWholeHours", "v", "inWholeMinutes", "x", "inWholeSeconds", "u", "inWholeMilliseconds", "t", "inWholeMicroseconds", "w", "inWholeNanoseconds", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1062:1\n37#1:1063\n37#1:1064\n37#1:1065\n37#1:1066\n37#1:1067\n500#1:1068\n517#1:1076\n170#2,6:1069\n1#3:1075\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n38#1:1063\n39#1:1064\n274#1:1065\n294#1:1066\n478#1:1067\n727#1:1068\n818#1:1076\n769#1:1069,6\n*E\n"})
public final class Duration implements Comparable<Duration> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final Companion f108853b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f108854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f108855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f108856e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f108857a;

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b:\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011R\u001f\u0010\u0018\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0018\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0018\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010$\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0015R\u001f\u0010$\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u001d\u001a\u0004\b%\u0010\u001bR\u001f\u0010$\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010!\u001a\u0004\b'\u0010\u001fR\u001f\u0010+\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b*\u0010\u0017\u001a\u0004\b)\u0010\u0015R\u001f\u0010+\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010\u001d\u001a\u0004\b,\u0010\u001bR\u001f\u0010+\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010!\u001a\u0004\b.\u0010\u001fR\u001f\u00102\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010\u0017\u001a\u0004\b0\u0010\u0015R\u001f\u00102\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010\u001d\u001a\u0004\b3\u0010\u001bR\u001f\u00102\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b6\u0010!\u001a\u0004\b5\u0010\u001fR\u001f\u00109\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010\u0017\u001a\u0004\b7\u0010\u0015R\u001f\u00109\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010\u001d\u001a\u0004\b:\u0010\u001bR\u001f\u00109\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010!\u001a\u0004\b<\u0010\u001fR\u001f\u0010@\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b?\u0010\u0017\u001a\u0004\b>\u0010\u0015R\u001f\u0010@\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bB\u0010\u001d\u001a\u0004\bA\u0010\u001bR\u001f\u0010@\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010!\u001a\u0004\bC\u0010\u001fR\u001f\u0010G\u001a\u00020\f*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bF\u0010\u0017\u001a\u0004\bE\u0010\u0015R\u001f\u0010G\u001a\u00020\f*\u00020\u00198Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bI\u0010\u001d\u001a\u0004\bH\u0010\u001bR\u001f\u0010G\u001a\u00020\f*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bK\u0010!\u001a\u0004\bJ\u0010\u001fR\u0017\u0010L\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bL\u0010\u001a\u001a\u0004\bM\u0010NR\u0017\u0010O\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bO\u0010\u001a\u001a\u0004\bP\u0010NR\u001a\u0010Q\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010\u001a\u001a\u0004\bR\u0010N¨\u0006S"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "", "value", "Lkotlin/time/DurationUnit;", "sourceUnit", "targetUnit", "a", "(DLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)D", "", "Lkotlin/time/Duration;", "U", "(Ljava/lang/String;)J", "V", "X", "(Ljava/lang/String;)Lkotlin/time/Duration;", "W", "", "I", "(I)J", "L", "(I)V", "nanoseconds", "", "J", "(J)J", "M", "(J)V", "H", "(D)J", "K", "(D)V", "p", "s", "microseconds", "q", "t", "o", "r", "v", "y", "milliseconds", "w", "z", "u", "x", "O", "R", "seconds", "P", "S", "N", "Q", "B", "E", "minutes", "C", "F", "A", "D", "i", "l", "hours", "j", "m", "h", "k", "c", "f", "days", "d", "g", "b", "e", "ZERO", "T", "()J", "INFINITE", "n", "NEG_INFINITE", "G", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final long A(double d10) {
            return DurationKt.v(d10, DurationUnit.MINUTES);
        }

        private final long B(int i10) {
            return DurationKt.w(i10, DurationUnit.MINUTES);
        }

        private final long C(long j10) {
            return DurationKt.x(j10, DurationUnit.MINUTES);
        }

        @InlineOnly
        public static /* synthetic */ void D(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void E(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void F(long j10) {
        }

        private final long H(double d10) {
            return DurationKt.v(d10, DurationUnit.NANOSECONDS);
        }

        private final long I(int i10) {
            return DurationKt.w(i10, DurationUnit.NANOSECONDS);
        }

        private final long J(long j10) {
            return DurationKt.x(j10, DurationUnit.NANOSECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void K(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void L(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void M(long j10) {
        }

        private final long N(double d10) {
            return DurationKt.v(d10, DurationUnit.SECONDS);
        }

        private final long O(int i10) {
            return DurationKt.w(i10, DurationUnit.SECONDS);
        }

        private final long P(long j10) {
            return DurationKt.x(j10, DurationUnit.SECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void Q(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void R(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void S(long j10) {
        }

        private final long b(double d10) {
            return DurationKt.v(d10, DurationUnit.DAYS);
        }

        private final long c(int i10) {
            return DurationKt.w(i10, DurationUnit.DAYS);
        }

        private final long d(long j10) {
            return DurationKt.x(j10, DurationUnit.DAYS);
        }

        @InlineOnly
        public static /* synthetic */ void e(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void f(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void g(long j10) {
        }

        private final long h(double d10) {
            return DurationKt.v(d10, DurationUnit.HOURS);
        }

        private final long i(int i10) {
            return DurationKt.w(i10, DurationUnit.HOURS);
        }

        private final long j(long j10) {
            return DurationKt.x(j10, DurationUnit.HOURS);
        }

        @InlineOnly
        public static /* synthetic */ void k(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void l(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void m(long j10) {
        }

        private final long o(double d10) {
            return DurationKt.v(d10, DurationUnit.MICROSECONDS);
        }

        private final long p(int i10) {
            return DurationKt.w(i10, DurationUnit.MICROSECONDS);
        }

        private final long q(long j10) {
            return DurationKt.x(j10, DurationUnit.MICROSECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void r(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void s(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void t(long j10) {
        }

        private final long u(double d10) {
            return DurationKt.v(d10, DurationUnit.MILLISECONDS);
        }

        private final long v(int i10) {
            return DurationKt.w(i10, DurationUnit.MILLISECONDS);
        }

        private final long w(long j10) {
            return DurationKt.x(j10, DurationUnit.MILLISECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void x(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void y(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void z(long j10) {
        }

        public final long G() {
            return Duration.f108856e;
        }

        public final long T() {
            return Duration.f108854c;
        }

        public final long U(@l String value) {
            Intrinsics.p(value, "value");
            try {
                return DurationKt.p(value, false);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("Invalid duration string format: '", value, "'."), e10);
            }
        }

        public final long V(@l String value) {
            Intrinsics.p(value, "value");
            try {
                return DurationKt.p(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("Invalid ISO duration string format: '", value, "'."), e10);
            }
        }

        @m
        public final Duration W(@l String value) {
            Intrinsics.p(value, "value");
            try {
                return Duration.f(DurationKt.p(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @m
        public final Duration X(@l String value) {
            Intrinsics.p(value, "value");
            try {
                return Duration.f(DurationKt.p(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @ExperimentalTime
        public final double a(double d10, @l DurationUnit sourceUnit, @l DurationUnit targetUnit) {
            Intrinsics.p(sourceUnit, "sourceUnit");
            Intrinsics.p(targetUnit, "targetUnit");
            return DurationUnitKt__DurationUnitJvmKt.a(d10, sourceUnit, targetUnit);
        }

        public final long n() {
            return Duration.f108855d;
        }

        private Companion() {
        }
    }

    static {
        i(0L);
        f108854c = 0L;
        f108855d = DurationKt.j(4611686018427387903L);
        f108856e = DurationKt.j(-4611686018427387903L);
    }

    private /* synthetic */ Duration(long j10) {
        this.f108857a = j10;
    }

    @PublishedApi
    public static /* synthetic */ void A() {
    }

    public static final int B(long j10) {
        if (L(j10)) {
            return 0;
        }
        return J(j10) ? (int) (((j10 >> 1) % ((long) 1000)) * ((long) 1000000)) : (int) ((j10 >> 1) % ((long) 1000000000));
    }

    @PublishedApi
    public static /* synthetic */ void C() {
    }

    public static final int D(long j10) {
        if (L(j10)) {
            return 0;
        }
        return (int) (Z(j10, DurationUnit.SECONDS) % ((long) 60));
    }

    private static final DurationUnit E(long j10) {
        return K(j10) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    private static final int F(long j10) {
        return ((int) j10) & 1;
    }

    private static final long G(long j10) {
        return j10 >> 1;
    }

    public static int H(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean I(long j10) {
        return !L(j10);
    }

    private static final boolean J(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean K(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean L(long j10) {
        return j10 == f108855d || j10 == f108856e;
    }

    public static final boolean M(long j10) {
        return j10 < 0;
    }

    public static final boolean N(long j10) {
        return j10 > 0;
    }

    public static final long O(long j10, long j11) {
        return P(j10, g0(j11));
    }

    public static final long P(long j10, long j11) {
        if (L(j10)) {
            if (I(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (L(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return J(j10) ? d(j10, j10 >> 1, j11 >> 1) : d(j10, j11 >> 1, j10 >> 1);
        }
        long j12 = (j10 >> 1) + (j11 >> 1);
        return K(j10) ? DurationKt.m(j12) : DurationKt.k(j12);
    }

    public static final long Q(long j10, double d10) {
        int iK0 = MathKt.K0(d10);
        if (iK0 == d10) {
            return R(j10, iK0);
        }
        DurationUnit durationUnitE = E(j10);
        return DurationKt.v(W(j10, durationUnitE) * d10, durationUnitE);
    }

    public static final long R(long j10, int i10) {
        if (L(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : g0(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f108854c;
        }
        long j11 = j10 >> 1;
        long j12 = i10;
        long j13 = j11 * j12;
        if (!K(j10)) {
            if (j13 / j12 == j11) {
                return DurationKt.j(RangesKt.L(j13, new LongRange(-4611686018427387903L, 4611686018427387903L)));
            }
            return Integer.signum(i10) * Long.signum(j11) > 0 ? f108855d : f108856e;
        }
        if (-2147483647L <= j11 && j11 < 2147483648L) {
            return DurationKt.l(j13);
        }
        if (j13 / j12 == j11) {
            return DurationKt.m(j13);
        }
        long j14 = 1000000;
        long j15 = j11 / j14;
        long j16 = j15 * j12;
        long j17 = (((j11 - (j15 * j14)) * j12) / j14) + j16;
        if (j16 / j12 != j15 || (j17 ^ j16) < 0) {
            return Integer.signum(i10) * Long.signum(j11) > 0 ? f108855d : f108856e;
        }
        return DurationKt.j(RangesKt.L(j17, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    }

    public static final <T> T S(long j10, @l Function2<? super Long, ? super Integer, ? extends T> action) {
        Intrinsics.p(action, "action");
        return action.invoke(Long.valueOf(Z(j10, DurationUnit.SECONDS)), Integer.valueOf(B(j10)));
    }

    public static final <T> T T(long j10, @l Function3<? super Long, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.p(action, "action");
        return action.r(Long.valueOf(Z(j10, DurationUnit.MINUTES)), Integer.valueOf(D(j10)), Integer.valueOf(B(j10)));
    }

    public static final <T> T U(long j10, @l Function4<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.p(action, "action");
        return action.H(Long.valueOf(Z(j10, DurationUnit.HOURS)), Integer.valueOf(z(j10)), Integer.valueOf(D(j10)), Integer.valueOf(B(j10)));
    }

    public static final <T> T V(long j10, @l Function5<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.p(action, "action");
        return action.v(Long.valueOf(Z(j10, DurationUnit.DAYS)), Integer.valueOf(q(j10)), Integer.valueOf(z(j10)), Integer.valueOf(D(j10)), Integer.valueOf(B(j10)));
    }

    public static final double W(long j10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        if (j10 == f108855d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f108856e) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.a(j10 >> 1, E(j10), unit);
    }

    public static final int X(long j10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        return (int) RangesKt.K(Z(j10, unit), n3.f6108h, n3.f6103c);
    }

    @l
    public static final String Y(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (M(j10)) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append("PT");
        long jO = o(j10);
        long jZ = Z(jO, DurationUnit.HOURS);
        int iZ = z(jO);
        int iD = D(jO);
        int iB = B(jO);
        long j11 = L(j10) ? 9999999999999L : jZ;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iD == 0 && iB == 0) ? false : true;
        if (iZ != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iZ);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            e(j10, sb2, iD, iB, 9, "S", true);
        }
        return sb2.toString();
    }

    public static final long Z(long j10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        if (j10 == f108855d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f108856e) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.b(j10 >> 1, E(j10), unit);
    }

    @l
    public static String b0(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f108855d) {
            return "Infinity";
        }
        if (j10 == f108856e) {
            return "-Infinity";
        }
        boolean zM = M(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        long jO = o(j10);
        long jZ = Z(jO, DurationUnit.DAYS);
        int iQ = q(jO);
        int iZ = z(jO);
        int iD = D(jO);
        int iB = B(jO);
        int i10 = 0;
        boolean z10 = jZ != 0;
        boolean z11 = iQ != 0;
        boolean z12 = iZ != 0;
        boolean z13 = (iD == 0 && iB == 0) ? false : true;
        if (z10) {
            sb2.append(jZ);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(StringUtil.SPACE);
            }
            sb2.append(iQ);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(StringUtil.SPACE);
            }
            sb2.append(iZ);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(StringUtil.SPACE);
            }
            if (iD != 0 || z10 || z11 || z12) {
                e(j10, sb2, iD, iB, 9, "s", false);
            } else if (iB >= 1000000) {
                e(j10, sb2, iB / 1000000, iB % 1000000, 6, "ms", false);
            } else if (iB >= 1000) {
                e(j10, sb2, iB / 1000, iB % 1000, 3, "us", false);
            } else {
                sb2.append(iB);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    @l
    public static final String c0(long j10, @l DurationUnit unit, int i10) {
        Intrinsics.p(unit, "unit");
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("decimals must be not negative, but was ", i10).toString());
        }
        double dW = W(j10, unit);
        if (Double.isInfinite(dW)) {
            return String.valueOf(dW);
        }
        if (i10 > 12) {
            i10 = 12;
        }
        return DurationJvmKt.b(dW, i10).concat(DurationUnitKt__DurationUnitKt.h(unit));
    }

    private static final long d(long j10, long j11, long j12) {
        long j13 = 1000000;
        long j14 = j12 / j13;
        long j15 = j11 + j14;
        if (-4611686018426L > j15 || j15 >= 4611686018427L) {
            return DurationKt.j(RangesKt.K(j15, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.l((j15 * j13) + (j12 - (j14 * j13)));
    }

    public static /* synthetic */ String d0(long j10, DurationUnit durationUnit, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c0(j10, durationUnit, i10);
    }

    private static final void e(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append(j.f116242a);
            String strM4 = StringsKt.m4(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strM4.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strM4.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strM4, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strM4, 0, i15);
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ Duration f(long j10) {
        return new Duration(j10);
    }

    public static final long f0(long j10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        DurationUnit durationUnitE = E(j10);
        if (unit.compareTo(durationUnitE) <= 0 || L(j10)) {
            return j10;
        }
        long j11 = j10 >> 1;
        return DurationKt.x(j11 - (j11 % DurationUnitKt__DurationUnitJvmKt.b(1L, unit, durationUnitE)), durationUnitE);
    }

    public static final long g0(long j10) {
        return DurationKt.i(-(j10 >> 1), ((int) j10) & 1);
    }

    public static int h(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.u(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return M(j10) ? -i10 : i10;
    }

    public static long i(long j10) {
        if (!DurationJvmKt.c()) {
            return j10;
        }
        if (K(j10)) {
            long j11 = j10 >> 1;
            if (-4611686018426999999L > j11 || j11 >= 4611686018427000000L) {
                throw new AssertionError(com.google.common.io.g.a(j11, " ns is out of nanoseconds range"));
            }
            return j10;
        }
        long j12 = j10 >> 1;
        if (-4611686018427387903L > j12 || j12 >= 4611686018427387904L) {
            throw new AssertionError(com.google.common.io.g.a(j12, " ms is out of milliseconds range"));
        }
        if (-4611686018426L > j12 || j12 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(com.google.common.io.g.a(j12, " ms is denormalized"));
    }

    public static final double j(long j10, long j11) {
        DurationUnit durationUnit = (DurationUnit) ComparisonsKt.X(E(j10), E(j11));
        return W(j10, durationUnit) / W(j11, durationUnit);
    }

    public static final long k(long j10, double d10) {
        int iK0 = MathKt.K0(d10);
        if (iK0 == d10 && iK0 != 0) {
            return l(j10, iK0);
        }
        DurationUnit durationUnitE = E(j10);
        return DurationKt.v(W(j10, durationUnitE) / d10, durationUnitE);
    }

    public static final long l(long j10, int i10) {
        if (i10 == 0) {
            if (N(j10)) {
                return f108855d;
            }
            if (M(j10)) {
                return f108856e;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (K(j10)) {
            return DurationKt.l((j10 >> 1) / ((long) i10));
        }
        if (L(j10)) {
            return R(j10, Integer.signum(i10));
        }
        long j11 = j10 >> 1;
        long j12 = i10;
        long j13 = j11 / j12;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return DurationKt.j(j13);
        }
        long j14 = 1000000;
        return DurationKt.l((j13 * j14) + (((j11 - (j13 * j12)) * j14) / j12));
    }

    public static boolean m(long j10, Object obj) {
        return (obj instanceof Duration) && j10 == ((Duration) obj).f108857a;
    }

    public static final boolean n(long j10, long j11) {
        return j10 == j11;
    }

    public static final long o(long j10) {
        return M(j10) ? g0(j10) : j10;
    }

    @PublishedApi
    public static /* synthetic */ void p() {
    }

    public static final int q(long j10) {
        if (L(j10)) {
            return 0;
        }
        return (int) (Z(j10, DurationUnit.HOURS) % ((long) 24));
    }

    public static final long r(long j10) {
        return Z(j10, DurationUnit.DAYS);
    }

    public static final long s(long j10) {
        return Z(j10, DurationUnit.HOURS);
    }

    public static final long t(long j10) {
        return Z(j10, DurationUnit.MICROSECONDS);
    }

    public static final long u(long j10) {
        return (J(j10) && I(j10)) ? j10 >> 1 : Z(j10, DurationUnit.MILLISECONDS);
    }

    public static final long v(long j10) {
        return Z(j10, DurationUnit.MINUTES);
    }

    public static final long w(long j10) {
        long j11 = j10 >> 1;
        if (K(j10)) {
            return j11;
        }
        if (j11 > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (j11 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return j11 * ((long) 1000000);
    }

    public static final long x(long j10) {
        return Z(j10, DurationUnit.SECONDS);
    }

    @PublishedApi
    public static /* synthetic */ void y() {
    }

    public static final int z(long j10) {
        if (L(j10)) {
            return 0;
        }
        return (int) (Z(j10, DurationUnit.MINUTES) % ((long) 60));
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        return h(this.f108857a, duration.f108857a);
    }

    public boolean equals(Object obj) {
        return m(this.f108857a, obj);
    }

    public int g(long j10) {
        return h(this.f108857a, j10);
    }

    public final /* synthetic */ long h0() {
        return this.f108857a;
    }

    public int hashCode() {
        return Long.hashCode(this.f108857a);
    }

    @l
    public String toString() {
        return b0(this.f108857a);
    }
}
package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010&\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b<\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001a(\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0087\b¢\u0006\u0004\b\u0001\u0010\u0004\u001a(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0087\b¢\u0006\u0004\b\u000b\u0010\u0004\u001aQ\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\f\u0010\t\u001a8\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u000e\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001aa\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u000e\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012\u001a8\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0014\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001aa\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0014\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018\u001a_\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012%\b\u0001\u0010\u001c\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001ag\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010 \u001a\u00020\u001f2%\b\u0001\u0010\u001c\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b!\u0010\"\u001a.\u0010$\u001a\u00020#\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0087\b¢\u0006\u0004\b$\u0010%\u001aA\u0010&\u001a\u00020#\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b&\u0010%\u001a:\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002H\u0087\b¢\u0006\u0004\b'\u0010(\u001aN\u0010+\u001a\u00028\u0001\"\u0014\b\u0000\u0010\u0011*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002*\u00028\u0001\"\u0004\b\u0001\u0010\u0015*\u00028\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b+\u0010,\u001a;\u0010/\u001a\u00020#\"\t\b\u0000\u0010\u0000¢\u0006\u0002\b-\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u0000H\u0087\n¢\u0006\u0004\b/\u00100\u001a=\u00101\u001a\u0004\u0018\u00018\u0001\"\t\b\u0000\u0010\u0000¢\u0006\u0002\b-\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u0000H\u0087\n¢\u0006\u0004\b1\u00102\u001a<\u00104\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010.\u001a\u00028\u00002\u0006\u00103\u001a\u00028\u0001H\u0087\n¢\u0006\u0004\b4\u00105\u001a3\u00106\u001a\u00020#\"\t\b\u0000\u0010\u0000¢\u0006\u0002\b-*\u000e\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0002\b\u00030\u00022\u0006\u0010.\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b6\u00100\u001a9\u00107\u001a\u00020#\"\u0004\b\u0000\u0010\u0000\"\t\b\u0001\u0010\u0001¢\u0006\u0002\b-*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u00103\u001a\u00028\u0001H\u0087\b¢\u0006\u0004\b7\u00100\u001a=\u00108\u001a\u0004\u0018\u00018\u0001\"\t\b\u0000\u0010\u0000¢\u0006\u0002\b-\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010.\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b8\u00102\u001a,\u0010:\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109H\u0087\n¢\u0006\u0004\b:\u0010;\u001a,\u0010<\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109H\u0087\n¢\u0006\u0004\b<\u0010;\u001a8\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109H\u0087\b¢\u0006\u0004\b=\u0010>\u001aR\u0010?\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b?\u0010@\u001aE\u0010A\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)H\u0080\bø\u0001\u0000¢\u0006\u0004\bA\u0010@\u001a3\u0010\u0000\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0000\u00102\u001aE\u0010B\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010.\u001a\u00028\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)H\u0086\bø\u0001\u0000¢\u0006\u0004\bB\u0010@\u001a@\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001090C\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0087\n¢\u0006\u0004\bD\u0010E\u001a>\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010G0F\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0087\n¢\u0006\u0004\bH\u0010E\u001ay\u0010K\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0015\"\u0018\b\u0003\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00020\n*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010I\u001a\u00028\u00032\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00028\u00020\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001ay\u0010M\u001a\u00028\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0015\"\u0018\b\u0003\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0002\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010I\u001a\u00028\u00032\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00028\u00020\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\bM\u0010L\u001aI\u0010N\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\bN\u0010O\u001aG\u0010Q\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060P¢\u0006\u0004\bQ\u0010R\u001aG\u0010T\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060S¢\u0006\u0004\bT\u0010U\u001ac\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0015*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00028\u00020\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001ac\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0015*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001e\u0010J\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00028\u00020\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\bX\u0010W\u001aQ\u0010Z\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\bZ\u0010W\u001aQ\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b[\u0010W\u001as\u0010\\\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010I\u001a\u00028\u00022\u001e\u0010Y\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b\\\u0010L\u001a]\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001e\u0010Y\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b]\u0010W\u001as\u0010^\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010I\u001a\u00028\u00022\u001e\u0010Y\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b^\u0010L\u001a]\u0010_\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001e\u0010Y\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000109\u0012\u0004\u0012\u00020#0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b_\u0010W\u001a;\u0010`\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060P¢\u0006\u0004\b`\u0010a\u001aQ\u0010b\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060P2\u0006\u0010I\u001a\u00028\u0002¢\u0006\u0004\bb\u0010c\u001a=\u0010d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\bd\u0010\t\u001aS\u0010e\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0006\u0010I\u001a\u00028\u0002¢\u0006\u0004\be\u0010f\u001a;\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060S¢\u0006\u0004\bg\u0010h\u001aQ\u0010i\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060S2\u0006\u0010I\u001a\u00028\u0002¢\u0006\u0004\bi\u0010j\u001a9\u0010k\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bk\u0010(\u001a9\u0010l\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bl\u0010(\u001aO\u0010m\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\u0011*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010I\u001a\u00028\u0002H\u0007¢\u0006\u0004\bm\u0010n\u001aN\u0010p\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\bp\u0010q\u001aT\u0010r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060PH\u0086\u0002¢\u0006\u0004\br\u0010s\u001aV\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005H\u0086\u0002¢\u0006\u0004\bt\u0010u\u001aT\u0010v\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060SH\u0086\u0002¢\u0006\u0004\bv\u0010w\u001aP\u0010y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0014\u0010x\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0002¢\u0006\u0004\by\u0010n\u001aD\u0010z\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0087\n¢\u0006\u0004\bz\u0010{\u001aJ\u0010|\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060PH\u0087\n¢\u0006\u0004\b|\u0010R\u001aL\u0010}\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005H\u0087\n¢\u0006\u0004\b}\u0010O\u001aJ\u0010~\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060SH\u0087\n¢\u0006\u0004\b~\u0010U\u001aE\u0010\u007f\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0087\n¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001aE\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010.\u001a\u00028\u0000H\u0087\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001aK\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000PH\u0087\u0002¢\u0006\u0005\b\u0084\u0001\u0010s\u001aN\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u000f\u0010\u0083\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005H\u0087\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001aK\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000SH\u0087\u0002¢\u0006\u0005\b\u0087\u0001\u0010w\u001a7\u0010\u0088\u0001\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010.\u001a\u00028\u0000H\u0087\n¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a=\u0010\u008a\u0001\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000PH\u0087\n¢\u0006\u0005\b\u008a\u0001\u0010R\u001a@\u0010\u008b\u0001\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u000f\u0010\u0083\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005H\u0087\n¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a=\u0010\u008d\u0001\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000SH\u0087\n¢\u0006\u0005\b\u008d\u0001\u0010U\u001a9\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0005\b\u008e\u0001\u0010(\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008f\u0001"}, d2 = {"K", "V", "", "z", "()Ljava/util/Map;", "", "Lkotlin/Pair;", "pairs", "W", "([Lkotlin/Pair;)Ljava/util/Map;", "", "i0", "j0", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "L", "()Ljava/util/HashMap;", "M", "([Lkotlin/Pair;)Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "R", "()Ljava/util/LinkedHashMap;", "S", "([Lkotlin/Pair;)Ljava/util/LinkedHashMap;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "t", "(Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "", "capacity", "s", "(ILkotlin/jvm/functions/Function1;)Ljava/util/Map;", "", "O", "(Ljava/util/Map;)Z", "P", "l0", "(Ljava/util/Map;)Ljava/util/Map;", "Lkotlin/Function0;", "defaultValue", "N", "(Ljava/util/Map;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlin/internal/OnlyInputTypes;", "key", "w", "(Ljava/util/Map;Ljava/lang/Object;)Z", "G", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "value", "A0", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)V", "x", "y", "z0", "", "u", "(Ljava/util/Map$Entry;)Ljava/lang/Object;", "v", "K0", "(Ljava/util/Map$Entry;)Lkotlin/Pair;", "H", "(Ljava/util/Map;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "I", "J", "", "Q", "(Ljava/util/Map;)Ljava/util/Iterator;", "", "", "h0", "destination", "transform", "Y", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "U", "y0", "(Ljava/util/Map;[Lkotlin/Pair;)V", "", "w0", "(Ljava/util/Map;Ljava/lang/Iterable;)V", "Lkotlin/sequences/Sequence;", "x0", "(Ljava/util/Map;Lkotlin/sequences/Sequence;)V", "X", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "T", "predicate", "B", "F", "E", "A", "D", "C", "B0", "(Ljava/lang/Iterable;)Ljava/util/Map;", "C0", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "H0", "I0", "([Lkotlin/Pair;Ljava/util/Map;)Ljava/util/Map;", "F0", "(Lkotlin/sequences/Sequence;)Ljava/util/Map;", "G0", "(Lkotlin/sequences/Sequence;Ljava/util/Map;)Ljava/util/Map;", "D0", "J0", "E0", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "pair", "o0", "(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;", "m0", "(Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map;", "q0", "(Ljava/util/Map;[Lkotlin/Pair;)Ljava/util/Map;", "p0", "(Ljava/util/Map;Lkotlin/sequences/Sequence;)Ljava/util/Map;", "map", "n0", "t0", "(Ljava/util/Map;Lkotlin/Pair;)V", "r0", "v0", "u0", "s0", "(Ljava/util/Map;Ljava/util/Map;)V", "a0", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;", "keys", "Z", "c0", "(Ljava/util/Map;[Ljava/lang/Object;)Ljava/util/Map;", "b0", "e0", "(Ljava/util/Map;Ljava/lang/Object;)V", "d0", "g0", "(Ljava/util/Map;[Ljava/lang/Object;)V", "f0", "k0", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension({"SMAP\nMaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,814:1\n413#1:824\n424#1:829\n521#1,6:834\n546#1,6:840\n1#2:815\n1252#3,4:816\n1252#3,4:820\n1252#3,4:825\n1252#3,4:830\n*S KotlinDebug\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n463#1:824\n478#1:829\n536#1:834,6\n561#1:840,6\n413#1:816,4\n424#1:820,4\n463#1:825,4\n478#1:830,4\n*E\n"})
public class i0 extends h0 {
    @qd.l
    public static final <K, V> Map<K, V> A(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @InlineOnly
    private static final <K, V> void A0(Map<K, V> map, K k10, V v10) {
        Intrinsics.p(map, "<this>");
        map.put(k10, v10);
    }

    @qd.l
    public static final <K, V> Map<K, V> B(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super K, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry.getKey()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @qd.l
    public static <K, V> Map<K, V> B0(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        Intrinsics.p(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0(iterable, linkedHashMap);
            return k0(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return z();
        }
        if (size == 1) {
            return h0.k((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.j(collection.size()));
        C0(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    @qd.l
    public static final <K, V> Map<K, V> C(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M C0(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> iterable, @qd.l M destination) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(destination, "destination");
        w0(destination, iterable);
        return destination;
    }

    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M D(@qd.l Map<? extends K, ? extends V> map, @qd.l M destination, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static <K, V> Map<K, V> D0(@qd.l Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? J0(map) : h0.o(map) : z();
    }

    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M E(@qd.l Map<? extends K, ? extends V> map, @qd.l M destination, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(predicate, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                destination.put(entry.getKey(), entry.getValue());
            }
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M E0(@qd.l Map<? extends K, ? extends V> map, @qd.l M destination) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(destination, "destination");
        destination.putAll(map);
        return destination;
    }

    @qd.l
    public static final <K, V> Map<K, V> F(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super V, Boolean> predicate) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(predicate, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (predicate.invoke(entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @qd.l
    public static final <K, V> Map<K, V> F0(@qd.l Sequence<? extends Pair<? extends K, ? extends V>> sequence) {
        Intrinsics.p(sequence, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        G0(sequence, linkedHashMap);
        return k0(linkedHashMap);
    }

    @InlineOnly
    private static final <K, V> V G(Map<? extends K, ? extends V> map, K k10) {
        Intrinsics.p(map, "<this>");
        return map.get(k10);
    }

    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M G0(@qd.l Sequence<? extends Pair<? extends K, ? extends V>> sequence, @qd.l M destination) {
        Intrinsics.p(sequence, "<this>");
        Intrinsics.p(destination, "destination");
        x0(destination, sequence);
        return destination;
    }

    @InlineOnly
    private static final <K, V> V H(Map<K, ? extends V> map, K k10, Function0<? extends V> defaultValue) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        V v10 = map.get(k10);
        return v10 == null ? defaultValue.invoke() : v10;
    }

    @qd.l
    public static <K, V> Map<K, V> H0(@qd.l Pair<? extends K, ? extends V>[] pairArr) {
        Intrinsics.p(pairArr, "<this>");
        int length = pairArr.length;
        if (length == 0) {
            return z();
        }
        if (length == 1) {
            return h0.k(pairArr[0]);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.j(pairArr.length));
        I0(pairArr, linkedHashMap);
        return linkedHashMap;
    }

    public static final <K, V> V I(@qd.l Map<K, ? extends V> map, K k10, @qd.l Function0<? extends V> defaultValue) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        V v10 = map.get(k10);
        return (v10 != null || map.containsKey(k10)) ? v10 : defaultValue.invoke();
    }

    @qd.l
    public static final <K, V, M extends Map<? super K, ? super V>> M I0(@qd.l Pair<? extends K, ? extends V>[] pairArr, @qd.l M destination) {
        Intrinsics.p(pairArr, "<this>");
        Intrinsics.p(destination, "destination");
        y0(destination, pairArr);
        return destination;
    }

    public static final <K, V> V J(@qd.l Map<K, V> map, K k10, @qd.l Function0<? extends V> defaultValue) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        V v10 = map.get(k10);
        if (v10 != null) {
            return v10;
        }
        V vInvoke = defaultValue.invoke();
        map.put(k10, vInvoke);
        return vInvoke;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static <K, V> Map<K, V> J0(@qd.l Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        return new LinkedHashMap(map);
    }

    @SinceKotlin(version = "1.1")
    public static <K, V> V K(@qd.l Map<K, ? extends V> map, K k10) {
        Intrinsics.p(map, "<this>");
        return (V) g0.a(map, k10);
    }

    @InlineOnly
    private static final <K, V> Pair<K, V> K0(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.p(entry, "<this>");
        return new Pair<>(entry.getKey(), entry.getValue());
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> HashMap<K, V> L() {
        return new HashMap<>();
    }

    @qd.l
    public static <K, V> HashMap<K, V> M(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        HashMap<K, V> map = new HashMap<>(h0.j(pairs.length));
        y0(map, pairs);
        return map;
    }

    /* JADX WARN: Incorrect types in method signature: <M::Ljava/util/Map<**>;:TR;R:Ljava/lang/Object;>(TM;Lkotlin/jvm/functions/Function0<+TR;>;)TR; */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final Object N(Map map, Function0 defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return map.isEmpty() ? defaultValue.invoke() : map;
    }

    @InlineOnly
    private static final <K, V> boolean O(Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        return !map.isEmpty();
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <K, V> boolean P(Map<? extends K, ? extends V> map) {
        return map == null || map.isEmpty();
    }

    @InlineOnly
    private static final <K, V> Iterator<Map.Entry<K, V>> Q(Map<? extends K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        return map.entrySet().iterator();
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> LinkedHashMap<K, V> R() {
        return new LinkedHashMap<>();
    }

    @qd.l
    public static <K, V> LinkedHashMap<K, V> S(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        LinkedHashMap<K, V> linkedHashMap = new LinkedHashMap<>(h0.j(pairs.length));
        I0(pairs, linkedHashMap);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <K, V, R> Map<R, V> T(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.j(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(transform.invoke(entry), entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <K, V, R, M extends Map<? super R, ? super V>> M U(@qd.l Map<? extends K, ? extends V> map, @qd.l M destination, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(transform, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            destination.put(transform.invoke(entry), entry.getValue());
        }
        return destination;
    }

    @InlineOnly
    private static final <K, V> Map<K, V> V() {
        return z();
    }

    @qd.l
    public static <K, V> Map<K, V> W(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        if (pairs.length <= 0) {
            return z();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.j(pairs.length));
        I0(pairs, linkedHashMap);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <K, V, R> Map<K, R> X(@qd.l Map<? extends K, ? extends V> map, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.j(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(entry.getKey(), transform.invoke(entry));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <K, V, R, M extends Map<? super K, ? super R>> M Y(@qd.l Map<? extends K, ? extends V> map, @qd.l M destination, @qd.l Function1<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(transform, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            destination.put(entry.getKey(), transform.invoke(entry));
        }
        return destination;
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <K, V> Map<K, V> Z(@qd.l Map<? extends K, ? extends V> map, @qd.l Iterable<? extends K> keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        Map mapJ0 = J0(map);
        v.J0(((LinkedHashMap) mapJ0).keySet(), keys);
        return k0(mapJ0);
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <K, V> Map<K, V> a0(@qd.l Map<? extends K, ? extends V> map, K k10) {
        Intrinsics.p(map, "<this>");
        Map mapJ0 = J0(map);
        mapJ0.remove(k10);
        return k0(mapJ0);
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <K, V> Map<K, V> b0(@qd.l Map<? extends K, ? extends V> map, @qd.l Sequence<? extends K> keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        Map mapJ0 = J0(map);
        v.L0(((LinkedHashMap) mapJ0).keySet(), keys);
        return k0(mapJ0);
    }

    @SinceKotlin(version = "1.1")
    @qd.l
    public static final <K, V> Map<K, V> c0(@qd.l Map<? extends K, ? extends V> map, @qd.l K[] keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        Map mapJ0 = J0(map);
        v.M0(((LinkedHashMap) mapJ0).keySet(), keys);
        return k0(mapJ0);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void d0(Map<K, V> map, Iterable<? extends K> keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        v.J0(map.keySet(), keys);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void e0(Map<K, V> map, K k10) {
        Intrinsics.p(map, "<this>");
        map.remove(k10);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void f0(Map<K, V> map, Sequence<? extends K> keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        v.L0(map.keySet(), keys);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> void g0(Map<K, V> map, K[] keys) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(keys, "keys");
        v.M0(map.keySet(), keys);
    }

    @InlineOnly
    @JvmName(name = "mutableIterator")
    private static final <K, V> Iterator<Map.Entry<K, V>> h0(Map<K, V> map) {
        Intrinsics.p(map, "<this>");
        return map.entrySet().iterator();
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <K, V> Map<K, V> i0() {
        return new LinkedHashMap();
    }

    @qd.l
    public static <K, V> Map<K, V> j0(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.j(pairs.length));
        y0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <K, V> Map<K, V> k0(@qd.l Map<K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : h0.o(map) : z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    private static final <K, V> Map<K, V> l0(Map<K, ? extends V> map) {
        return map == 0 ? z() : map;
    }

    @qd.l
    public static final <K, V> Map<K, V> m0(@qd.l Map<? extends K, ? extends V> map, @qd.l Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        if (map.isEmpty()) {
            return B0(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        w0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    @qd.l
    public static <K, V> Map<K, V> n0(@qd.l Map<? extends K, ? extends V> map, @qd.l Map<? extends K, ? extends V> map2) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @qd.l
    public static <K, V> Map<K, V> o0(@qd.l Map<? extends K, ? extends V> map, @qd.l Pair<? extends K, ? extends V> pair) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pair, "pair");
        if (map.isEmpty()) {
            return h0.k(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.e(), pair.f());
        return linkedHashMap;
    }

    @qd.l
    public static final <K, V> Map<K, V> p0(@qd.l Map<? extends K, ? extends V> map, @qd.l Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        x0(linkedHashMap, pairs);
        return k0(linkedHashMap);
    }

    @qd.l
    public static final <K, V> Map<K, V> q0(@qd.l Map<? extends K, ? extends V> map, @qd.l Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        if (map.isEmpty()) {
            return H0(pairs);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        y0(linkedHashMap, pairs);
        return linkedHashMap;
    }

    @InlineOnly
    private static final <K, V> void r0(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        w0(map, pairs);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final <K, V> Map<K, V> s(int i10, @BuilderInference Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        MapBuilder mapBuilder = new MapBuilder(i10);
        builderAction.invoke(mapBuilder);
        return h0.d(mapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InlineOnly
    private static final <K, V> void s0(Map<? super K, ? super V> map, Map<K, ? extends V> map2) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(map2, "map");
        map.putAll(map2);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final <K, V> Map<K, V> t(@BuilderInference Function1<? super Map<K, V>, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        MapBuilder mapBuilder = new MapBuilder();
        builderAction.invoke(mapBuilder);
        return h0.d(mapBuilder);
    }

    @InlineOnly
    private static final <K, V> void t0(Map<? super K, ? super V> map, Pair<? extends K, ? extends V> pair) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pair, "pair");
        map.put(pair.e(), pair.f());
    }

    @InlineOnly
    private static final <K, V> K u(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.p(entry, "<this>");
        return entry.getKey();
    }

    @InlineOnly
    private static final <K, V> void u0(Map<? super K, ? super V> map, Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        x0(map, pairs);
    }

    @InlineOnly
    private static final <K, V> V v(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.p(entry, "<this>");
        return entry.getValue();
    }

    @InlineOnly
    private static final <K, V> void v0(Map<? super K, ? super V> map, Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        y0(map, pairs);
    }

    @InlineOnly
    private static final <K, V> boolean w(Map<? extends K, ? extends V> map, K k10) {
        Intrinsics.p(map, "<this>");
        return map.containsKey(k10);
    }

    public static <K, V> void w0(@qd.l Map<? super K, ? super V> map, @qd.l Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.a(), pair.b());
        }
    }

    @InlineOnly
    private static final <K> boolean x(Map<? extends K, ?> map, K k10) {
        Intrinsics.p(map, "<this>");
        return map.containsKey(k10);
    }

    public static <K, V> void x0(@qd.l Map<? super K, ? super V> map, @qd.l Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.a(), pair.b());
        }
    }

    @InlineOnly
    private static final <K, V> boolean y(Map<K, ? extends V> map, V v10) {
        Intrinsics.p(map, "<this>");
        return map.containsValue(v10);
    }

    public static <K, V> void y0(@qd.l Map<? super K, ? super V> map, @qd.l Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.p(map, "<this>");
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            map.put(pair.a(), pair.b());
        }
    }

    @qd.l
    public static <K, V> Map<K, V> z() {
        b0 b0Var = b0.f107901a;
        Intrinsics.n(b0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return b0Var;
    }

    @InlineOnly
    private static final <K, V> V z0(Map<? extends K, V> map, K k10) {
        Intrinsics.p(map, "<this>");
        return (V) TypeIntrinsics.k(map).remove(k10);
    }
}
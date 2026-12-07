package androidx.compose.ui.text;

import a1.d;
import a1.e;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.style.a;
import androidx.compose.ui.text.style.e;
import androidx.compose.ui.text.style.j;
import androidx.compose.ui.text.style.l;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.style.u;
import androidx.compose.ui.text.style.w;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: Savers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000â\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\t\u001a\u00020\u0003\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001aR\u0010\f\u001a\u0004\u0018\u00018\u0003\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0003\"\u0006\b\u0003\u0010\u000b\u0018\u00012\b\u0010\u0005\u001a\u0004\u0018\u00018\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\f\u0010\r\u001a\u0080\u0001\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0004*\u00020\u00032.\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000e¢\u0006\u0002\b\u00112#\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080\b¢\u0006\u0004\b\u001a\u0010\u0019\"&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\".\u0010$\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\"0!\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001d\".\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\"\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b%\u0010\u001d\u0012\u0004\b&\u0010'\" \u0010+\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001d\"&\u0010/\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b-\u0010\u001d\u0012\u0004\b.\u0010'\" \u00102\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001d\" \u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001d\"&\u00109\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010\u001d\u001a\u0004\b8\u0010\u001f\"&\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010\u001d\u001a\u0004\b<\u0010\u001f\"&\u0010A\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010\u001d\u001a\u0004\b@\u0010\u001f\" \u0010D\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u001d\" \u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010\u001d\" \u0010J\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u001d\" \u0010M\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010\u001d\" \u0010P\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u001d\" \u0010S\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010\u001d\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u001d\" \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\" \u0010]\u001a\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010Y\" \u0010`\u001a\u000e\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010Y\" \u0010c\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010Y\"&\u0010g\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010\u001d\u001a\u0004\bf\u0010\u001f\"&\u0010k\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010\u001d\u001a\u0004\bj\u0010\u001f\" \u0010n\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010Y\"&\u0010s\u001a\u000e\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u00030\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010Y\u001a\u0004\bq\u0010r\" \u0010v\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010Y\" \u0010y\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010\u001d\" \u0010|\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010\u001d\" \u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u00030\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u001d\"#\u0010\u0082\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010Y\"#\u0010\u0085\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010Y\"#\u0010\u0088\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010Y\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u0089\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u008d\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u0090\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u0093\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u0096\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u0099\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u009c\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00030\u0000*\u00030\u009f\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020\u00030\u0000*\u00030¢\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u00030\u0000*\u00030¥\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00030\u0000*\u00030¨\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u00030\u0000*\u00030«\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020\u00030\u0000*\u00030®\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020\u00030\u0000*\u00030±\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u00030\u0000*\u00030´\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\u00030\u0000*\u00030·\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020\u00030\u0000*\u00030º\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00030\u0000*\u00030½\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001\"(\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u00030\u0000*\u00030À\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001\")\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u00030\u0000*\u00030Ã\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010Å\u0001\")\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\u00030\u0000*\u00030Æ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001\")\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u00030\u0000*\u00030É\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001¨\u0006Ì\u0001"}, d2 = {"Landroidx/compose/runtime/saveable/d0;", "T", "Original", "", "Saveable", "value", "saver", "Landroidx/compose/runtime/saveable/h0;", "scope", "d2", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/h0;)Ljava/lang/Object;", "Result", "b2", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "save", "Lkotlin/Function1;", "restore", "Landroidx/compose/ui/text/n0;", "Q0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/n0;", "c2", "(Ljava/lang/Object;)Ljava/lang/Object;", "a2", "Landroidx/compose/ui/text/f;", "a", "Landroidx/compose/runtime/saveable/d0;", "v1", "()Landroidx/compose/runtime/saveable/d0;", "AnnotatedStringSaver", "", "Landroidx/compose/ui/text/f$e;", "b", "AnnotationRangeListSaver", "c", "w1", "()V", "AnnotationRangeSaver", "Landroidx/compose/ui/text/z4;", "d", "VerbatimTtsAnnotationSaver", "Landroidx/compose/ui/text/y4;", "e", "Z1", "UrlAnnotationSaver", "Landroidx/compose/ui/text/c0$b;", "f", "LinkSaver", "Landroidx/compose/ui/text/c0$a;", "g", "ClickableSaver", "Landroidx/compose/ui/text/u0;", "h", "z1", "ParagraphStyleSaver", "Landroidx/compose/ui/text/z3;", "i", "W1", "SpanStyleSaver", "Landroidx/compose/ui/text/n4;", "j", "X1", "TextLinkStylesSaver", "Landroidx/compose/ui/text/style/n;", "k", "TextDecorationSaver", "Landroidx/compose/ui/text/style/u;", "l", "TextGeometricTransformSaver", "Landroidx/compose/ui/text/style/w;", "m", "TextIndentSaver", "Landroidx/compose/ui/text/font/v0;", "n", "FontWeightSaver", "Landroidx/compose/ui/text/style/a;", "o", "BaselineShiftSaver", "Landroidx/compose/ui/text/t4;", "p", "TextRangeSaver", "Landroidx/compose/ui/graphics/h5;", "q", "ShadowSaver", "Landroidx/compose/ui/graphics/h2;", "r", "Landroidx/compose/ui/text/n0;", "ColorSaver", "Landroidx/compose/ui/text/style/l;", "s", "TextAlignSaver", "Landroidx/compose/ui/text/style/o;", "t", "TextDirectionSaver", "Landroidx/compose/ui/text/style/e;", "u", "HyphensSaver", "Landroidx/compose/ui/text/font/q0;", "v", "x1", "FontStyleSaver", "Landroidx/compose/ui/text/font/r0;", "w", "y1", "FontSynthesisSaver", "Landroidx/compose/ui/unit/a0;", "x", "TextUnitSaver", "Landroidx/compose/ui/unit/c0;", "y", "Y1", "()Landroidx/compose/ui/text/n0;", "TextUnitTypeSaver", "Lo0/g;", "z", "OffsetSaver", "La1/e;", "A", "LocaleListSaver", "La1/d;", "B", "LocaleSaver", "Landroidx/compose/ui/text/style/j;", "C", "LineHeightStyleSaver", "Landroidx/compose/ui/text/style/j$a;", "D", "LineHeightStyleAlignmentSaver", "Landroidx/compose/ui/text/style/j$d;", "E", "LineHeightStyleTrimSaver", "Landroidx/compose/ui/text/style/j$c;", "F", "LineHeightStyleModeSaver", "Landroidx/compose/ui/text/style/n$a;", "P1", "(Landroidx/compose/ui/text/style/n$a;)Landroidx/compose/runtime/saveable/d0;", "Saver", "Landroidx/compose/ui/text/style/u$a;", "R1", "(Landroidx/compose/ui/text/style/u$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/w$a;", "S1", "(Landroidx/compose/ui/text/style/w$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/font/v0$a;", "H1", "(Landroidx/compose/ui/text/font/v0$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/a$a;", "I1", "(Landroidx/compose/ui/text/style/a$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/t4$a;", "E1", "(Landroidx/compose/ui/text/t4$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/graphics/h5$a;", "D1", "(Landroidx/compose/ui/graphics/h5$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/graphics/h2$a;", "C1", "(Landroidx/compose/ui/graphics/h2$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/l$a;", "O1", "(Landroidx/compose/ui/text/style/l$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/o$a;", "Q1", "(Landroidx/compose/ui/text/style/o$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/e$a;", "J1", "(Landroidx/compose/ui/text/style/e$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/font/q0$a;", "F1", "(Landroidx/compose/ui/text/font/q0$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/font/r0$a;", "G1", "(Landroidx/compose/ui/text/font/r0$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/unit/a0$a;", "T1", "(Landroidx/compose/ui/unit/a0$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/unit/c0$a;", "U1", "(Landroidx/compose/ui/unit/c0$a;)Landroidx/compose/runtime/saveable/d0;", "Lo0/g$a;", "V1", "(Lo0/g$a;)Landroidx/compose/runtime/saveable/d0;", "La1/e$a;", "B1", "(La1/e$a;)Landroidx/compose/runtime/saveable/d0;", "La1/d$a;", "A1", "(La1/d$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/j$b;", "L1", "(Landroidx/compose/ui/text/style/j$b;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/j$a$a;", "K1", "(Landroidx/compose/ui/text/style/j$a$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/j$d$a;", "N1", "(Landroidx/compose/ui/text/style/j$d$a;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/text/style/j$c$a;", "M1", "(Landroidx/compose/ui/text/style/j$c$a;)Landroidx/compose/runtime/saveable/d0;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,622:1\n73#1,2:624\n101#1:627\n73#1,2:642\n101#1:647\n101#1:649\n101#1:651\n101#1:653\n73#1,2:655\n73#1,2:658\n73#1,2:661\n73#1,2:664\n73#1,2:667\n73#1,2:670\n101#1:673\n101#1:675\n101#1:677\n101#1:679\n73#1,2:681\n101#1:684\n73#1,2:686\n73#1,2:689\n73#1,2:692\n73#1,2:695\n73#1,2:698\n73#1,2:701\n73#1,2:704\n73#1,2:707\n73#1,2:710\n73#1,2:713\n73#1,2:716\n73#1,2:719\n73#1,2:722\n73#1,2:725\n73#1,2:728\n101#1:731\n73#1,2:733\n73#1,2:736\n73#1,2:739\n73#1,2:742\n73#1,2:745\n73#1,2:748\n73#1,2:751\n73#1,2:754\n73#1,2:757\n73#1,2:760\n73#1,2:763\n73#1,2:766\n73#1,2:769\n101#1:772\n73#1,2:774\n73#1,2:777\n101#1:780\n101#1:782\n73#1,2:784\n101#1:791\n73#1,2:810\n73#1,2:815\n73#1,2:818\n73#1,2:821\n1#2:623\n1#2:626\n1#2:628\n1#2:644\n1#2:648\n1#2:650\n1#2:652\n1#2:654\n1#2:657\n1#2:660\n1#2:663\n1#2:666\n1#2:669\n1#2:672\n1#2:674\n1#2:676\n1#2:678\n1#2:680\n1#2:683\n1#2:685\n1#2:688\n1#2:691\n1#2:694\n1#2:697\n1#2:700\n1#2:703\n1#2:706\n1#2:709\n1#2:712\n1#2:715\n1#2:718\n1#2:721\n1#2:724\n1#2:727\n1#2:730\n1#2:732\n1#2:735\n1#2:738\n1#2:741\n1#2:744\n1#2:747\n1#2:750\n1#2:753\n1#2:756\n1#2:759\n1#2:762\n1#2:765\n1#2:768\n1#2:771\n1#2:773\n1#2:776\n1#2:779\n1#2:781\n1#2:783\n1#2:792\n1#2:812\n1#2:817\n1#2:820\n1#2:823\n151#3,2:629\n35#3,5:631\n153#3:636\n151#3,2:637\n35#3,3:639\n39#3:645\n153#3:646\n151#3,2:797\n35#3,5:799\n153#3:804\n151#3,2:805\n35#3,3:807\n39#3:813\n153#3:814\n65#4:786\n69#4:789\n60#5:787\n70#5:790\n53#5,3:794\n23#6:788\n30#7:793\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt\n*L\n111#1:624,2\n112#1:627\n122#1:642,2\n172#1:647\n173#1:649\n174#1:651\n175#1:653\n179#1:655,2\n183#1:658,2\n187#1:661,2\n191#1:664,2\n195#1:667,2\n199#1:670,2\n203#1:673\n218#1:675\n223#1:677\n231#1:679\n232#1:681,2\n243#1:684\n244#1:686,2\n271#1:689,2\n272#1:692,2\n273#1:695,2\n274#1:698,2\n275#1:701,2\n276#1:704,2\n277#1:707,2\n278#1:710,2\n279#1:713,2\n307#1:716,2\n308#1:719,2\n309#1:722,2\n310#1:725,2\n311#1:728,2\n313#1:731\n314#1:733,2\n315#1:736,2\n316#1:739,2\n317#1:742,2\n318#1:745,2\n319#1:748,2\n320#1:751,2\n337#1:754,2\n338#1:757,2\n339#1:760,2\n340#1:763,2\n377#1:766,2\n378#1:769,2\n403#1:772\n422#1:774,2\n423#1:777,2\n424#1:780\n500#1:782\n500#1:784,2\n543#1:791\n556#1:810,2\n584#1:815,2\n585#1:818,2\n586#1:821,2\n111#1:626\n112#1:628\n122#1:644\n172#1:648\n173#1:650\n174#1:652\n175#1:654\n179#1:657\n183#1:660\n187#1:663\n191#1:666\n195#1:669\n199#1:672\n203#1:674\n218#1:676\n223#1:678\n231#1:680\n232#1:683\n243#1:685\n244#1:688\n271#1:691\n272#1:694\n273#1:697\n274#1:700\n275#1:703\n276#1:706\n277#1:709\n278#1:712\n279#1:715\n307#1:718\n308#1:721\n309#1:724\n310#1:727\n311#1:730\n313#1:732\n314#1:735\n315#1:738\n316#1:741\n317#1:744\n318#1:747\n319#1:750\n320#1:753\n337#1:756\n338#1:759\n339#1:762\n340#1:765\n377#1:768\n378#1:771\n403#1:773\n422#1:776\n423#1:779\n424#1:781\n500#1:783\n543#1:792\n556#1:812\n584#1:817\n585#1:820\n586#1:823\n118#1:629,2\n118#1:631,5\n118#1:636\n121#1:637,2\n121#1:639,3\n121#1:645\n121#1:646\n553#1:797,2\n553#1:799,5\n553#1:804\n556#1:805,2\n556#1:807,3\n556#1:813\n556#1:814\n535#1:786\n535#1:789\n535#1:787\n535#1:790\n543#1:794,3\n535#1:788\n543#1:793\n*E\n"})
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<f, Object> f36841a = androidx.compose.runtime.saveable.g0.e(new d1(), new f1());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<List<f.e<? extends Object>>, Object> f36842b = androidx.compose.runtime.saveable.g0.e(new r1(), new d2());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<f.e<? extends Object>, Object> f36843c = androidx.compose.runtime.saveable.g0.e(new p2(), new b3());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<z4, Object> f36844d = androidx.compose.runtime.saveable.g0.e(new e3(), new f3());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<y4, Object> f36845e = androidx.compose.runtime.saveable.g0.e(new h3(), new i3());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<c0.b, Object> f36846f = androidx.compose.runtime.saveable.g0.e(new o1(), new z1());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<c0.a, Object> f36847g = androidx.compose.runtime.saveable.g0.e(new k2(), new v2());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<u0, Object> f36848h = androidx.compose.runtime.saveable.g0.e(new g3(), new j3());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<z3, Object> f36849i = androidx.compose.runtime.saveable.g0.e(new k3(), new l3());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<n4, Object> f36850j = androidx.compose.runtime.saveable.g0.e(new m3(), new e1());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.n, Object> f36851k = androidx.compose.runtime.saveable.g0.e(new g1(), new h1());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.u, Object> f36852l = androidx.compose.runtime.saveable.g0.e(new i1(), new j1());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.w, Object> f36853m = androidx.compose.runtime.saveable.g0.e(new k1(), new l1());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.v0, Object> f36854n = androidx.compose.runtime.saveable.g0.e(new m1(), new n1());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.a, Object> f36855o = androidx.compose.runtime.saveable.g0.e(new p1(), new q1());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<t4, Object> f36856p = androidx.compose.runtime.saveable.g0.e(new s1(), new t1());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<h5, Object> f36857q = androidx.compose.runtime.saveable.g0.e(new u1(), new v1());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.graphics.h2, Object> f36858r = new c(a.f36867a, b.f36868a);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.text.style.l, Object> f36859s = new c(new w1(), new x1());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.text.style.o, Object> f36860t = new c(new y1(), new a2());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.text.style.e, Object> f36861u = new c(new b2(), new c2());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.q0, Object> f36862v = androidx.compose.runtime.saveable.g0.e(new e2(), new f2());

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.r0, Object> f36863w = androidx.compose.runtime.saveable.g0.e(new g2(), new h2());

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.unit.a0, Object> f36864x = new c(new i2(), new j2());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final n0<androidx.compose.ui.unit.c0, Object> f36865y = new c(new l2(), new m2());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final n0<o0.g, Object> f36866z = new c(new n2(), new o2());

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<a1.e, Object> A = androidx.compose.runtime.saveable.g0.e(new q2(), new r2());

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<a1.d, Object> B = androidx.compose.runtime.saveable.g0.e(new s2(), new t2());

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.j, Object> C = androidx.compose.runtime.saveable.g0.e(new u2(), new w2());

    @qd.l
    private static final n0<j.a, Object> D = new c(new x2(), new y2());

    @qd.l
    private static final n0<j.d, Object> E = new c(new z2(), new a3());

    @qd.l
    private static final n0<j.c, Object> F = new c(new c3(), new d3());

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSavers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,622:1\n640#2:623\n*S KotlinDebug\n*F\n+ 1 Savers.kt\nandroidx/compose/ui/text/SaversKt$ColorSaver$1\n*L\n435#1:623\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.saveable.h0, androidx.compose.ui.graphics.h2, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36867a = new a();

        a() {
        }

        public final Object d(androidx.compose.runtime.saveable.h0 h0Var, long j10) {
            return j10 == 16 ? Boolean.FALSE : Integer.valueOf(androidx.compose.ui.graphics.j2.t(j10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.graphics.h2 h2Var) {
            return d(h0Var, h2Var.M());
        }
    }

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function1<Object, androidx.compose.ui.graphics.h2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f36868a = new b();

        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.graphics.h2 invoke(Object obj) {
            if (Intrinsics.g(obj, Boolean.FALSE)) {
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                return androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.k());
            }
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
            return androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.b(((Integer) obj).intValue()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/text/n3$c", "Landroidx/compose/ui/text/n0;", "Landroidx/compose/runtime/saveable/h0;", "value", "a", "(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<Original, Saveable> implements n0<Original, Saveable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.saveable.h0, Original, Saveable> f36869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Saveable, Original> f36870b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.saveable.h0, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
            this.f36869a = function2;
            this.f36870b = function1;
        }

        @Override // androidx.compose.runtime.saveable.d0
        public Saveable a(androidx.compose.runtime.saveable.h0 h0Var, Original original) {
            return this.f36869a.invoke(h0Var, original);
        }

        @Override // androidx.compose.runtime.saveable.d0
        public Original b(Saveable saveable) {
            return this.f36870b.invoke(saveable);
        }
    }

    /* JADX INFO: compiled from: Savers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36871a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.Paragraph.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.Span.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.VerbatimTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.Url.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o.Link.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o.Clickable.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o.String.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f36871a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object A0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.e eVar) {
        return Integer.valueOf(eVar.k());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<a1.d, Object> A1(@qd.l d.a aVar) {
        return B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.e B0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return androidx.compose.ui.text.style.e.d(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<a1.e, Object> B1(@qd.l e.a aVar) {
        return A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object C0(androidx.compose.runtime.saveable.h0 h0Var, j.a aVar) {
        return Float.valueOf(aVar.k());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.graphics.h2, Object> C1(@qd.l h2.a aVar) {
        return f36858r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j.a D0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) obj).floatValue();
        j.a.f(fFloatValue);
        return j.a.e(fFloatValue);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<h5, Object> D1(@qd.l h5.a aVar) {
        return f36857q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E0(androidx.compose.runtime.saveable.h0 h0Var, j.c cVar) {
        return Integer.valueOf(cVar.j());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<t4, Object> E1(@qd.l t4.a aVar) {
        return f36856p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j.c F0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return j.c.d(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.q0, Object> F1(@qd.l q0.a aVar) {
        return f36862v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object G0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.j jVar) {
        j.a aVarE = j.a.e(jVar.d());
        j.a.C0287a c0287a = j.a.f37028b;
        return CollectionsKt.t(d2(aVarE, D, h0Var), d2(j.d.e(jVar.f()), E, h0Var), d2(j.c.d(jVar.e()), F, h0Var));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.r0, Object> G1(@qd.l r0.a aVar) {
        return f36863w;
    }

    public static Object H(androidx.compose.runtime.saveable.h0 h0Var, y4 y4Var) {
        return y4Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.j H0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        j.a.C0287a c0287a = j.a.f37028b;
        n0<j.a, Object> n0Var = D;
        Boolean bool = Boolean.FALSE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        j.a aVar = ((Intrinsics.g(obj2, bool) && n0Var == null) || obj2 == null) ? null : (j.a) n0Var.b(obj2);
        Intrinsics.m(aVar);
        float fK = aVar.k();
        Object obj3 = list.get(1);
        n0<j.d, Object> n0Var2 = E;
        j.d dVar = ((Intrinsics.g(obj3, bool) && n0Var2 == null) || obj3 == null) ? null : (j.d) n0Var2.b(obj3);
        Intrinsics.m(dVar);
        int iM = dVar.m();
        Object obj4 = list.get(2);
        n0<j.c, Object> n0Var3 = F;
        j.c cVar = ((Intrinsics.g(obj4, bool) && n0Var3 == null) || obj4 == null) ? null : (j.c) n0Var3.b(obj4);
        Intrinsics.m(cVar);
        return new androidx.compose.ui.text.style.j(fK, iM, cVar.j(), defaultConstructorMarker);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.v0, Object> H1(@qd.l v0.a aVar) {
        return f36854n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object I0(androidx.compose.runtime.saveable.h0 h0Var, j.d dVar) {
        return Integer.valueOf(dVar.m());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.a, Object> I1(@qd.l a.C0286a c0286a) {
        return f36855o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j.d J0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return j.d.e(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.e, Object> J1(@qd.l e.a aVar) {
        return f36861u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object K0(androidx.compose.runtime.saveable.h0 h0Var, c0.b bVar) {
        return CollectionsKt.t(bVar.e(), d2(bVar.b(), f36850j, h0Var));
    }

    private static final androidx.compose.runtime.saveable.d0<j.a, Object> K1(j.a.C0287a c0287a) {
        return D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0.b L0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        n4 n4Var = null;
        String str = obj2 != null ? (String) obj2 : null;
        Intrinsics.m(str);
        Object obj3 = list.get(1);
        androidx.compose.runtime.saveable.d0<n4, Object> d0Var = f36850j;
        if ((!Intrinsics.g(obj3, Boolean.FALSE) || (d0Var instanceof n0)) && obj3 != null) {
            n4Var = (n4) d0Var.b(obj3);
        }
        return new c0.b(str, n4Var, null, 4, null);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.j, Object> L1(@qd.l j.b bVar) {
        return C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object M0(androidx.compose.runtime.saveable.h0 h0Var, a1.e eVar) {
        List listJ = eVar.j();
        ArrayList arrayList = new ArrayList(listJ.size());
        int size = listJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(d2((a1.d) listJ.get(i10), B, h0Var));
        }
        return arrayList;
    }

    private static final androidx.compose.runtime.saveable.d0<j.c, Object> M1(j.c.a aVar) {
        return F;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1.e N0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            androidx.compose.runtime.saveable.d0<a1.d, Object> d0Var = B;
            a1.d dVar = null;
            if ((!Intrinsics.g(obj2, Boolean.FALSE) || (d0Var instanceof n0)) && obj2 != null) {
                dVar = (a1.d) d0Var.b(obj2);
            }
            Intrinsics.m(dVar);
            arrayList.add(dVar);
        }
        return new a1.e(arrayList);
    }

    private static final androidx.compose.runtime.saveable.d0<j.d, Object> N1(j.d.a aVar) {
        return E;
    }

    private static final Object O0(androidx.compose.runtime.saveable.h0 h0Var, a1.d dVar) {
        return dVar.e();
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.l, Object> O1(@qd.l l.a aVar) {
        return f36859s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1.d P0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.String");
        return new a1.d((String) obj);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.n, Object> P1(@qd.l n.a aVar) {
        return f36851k;
    }

    private static final <Original, Saveable> n0<Original, Saveable> Q0(Function2<? super androidx.compose.runtime.saveable.h0, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
        return new c(function2, function1);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.o, Object> Q1(@qd.l o.a aVar) {
        return f36860t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object R0(androidx.compose.runtime.saveable.h0 h0Var, o0.g gVar) {
        o0.g.f114490b.getClass();
        return gVar == null ? false : o0.g.l(gVar.B(), o0.g.f114493e) ? Boolean.FALSE : CollectionsKt.t(Float.valueOf(Float.intBitsToFloat((int) (gVar.B() >> 32))), Float.valueOf(Float.intBitsToFloat((int) (gVar.B() & 4294967295L))));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.u, Object> R1(@qd.l u.a aVar) {
        return f36852l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g S0(Object obj) {
        if (Intrinsics.g(obj, Boolean.FALSE)) {
            o0.g.f114490b.getClass();
            return o0.g.d(o0.g.f114493e);
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f10 = obj2 != null ? (Float) obj2 : null;
        Intrinsics.m(f10);
        float fFloatValue = f10.floatValue();
        Object obj3 = list.get(1);
        Float f11 = obj3 != null ? (Float) obj3 : null;
        Intrinsics.m(f11);
        return o0.g.d((((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f11.floatValue())) & 4294967295L));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.w, Object> S1(@qd.l w.a aVar) {
        return f36853m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object T0(androidx.compose.runtime.saveable.h0 h0Var, u0 u0Var) {
        Object objD2 = d2(androidx.compose.ui.text.style.l.h(u0Var.v()), f36859s, h0Var);
        Object objD22 = d2(androidx.compose.ui.text.style.o.g(u0Var.y()), f36860t, h0Var);
        androidx.compose.ui.unit.a0 a0VarC = androidx.compose.ui.unit.a0.c(u0Var.q());
        a0.a aVar = androidx.compose.ui.unit.a0.f37194b;
        Object objD23 = d2(a0VarC, f36864x, h0Var);
        androidx.compose.ui.text.style.w wVarZ = u0Var.z();
        w.a aVar2 = androidx.compose.ui.text.style.w.f37081c;
        Object objD24 = d2(wVarZ, f36853m, h0Var);
        Object objD25 = d2(u0Var.s(), y3.w(y0.f37159c), h0Var);
        androidx.compose.ui.text.style.j jVarR = u0Var.r();
        j.b bVar = androidx.compose.ui.text.style.j.f37022d;
        return CollectionsKt.t(objD2, objD22, objD23, objD24, objD25, d2(jVarR, C, h0Var), d2(androidx.compose.ui.text.style.g.e(u0Var.p()), y3.x(androidx.compose.ui.text.style.g.f36998b), h0Var), d2(androidx.compose.ui.text.style.e.d(u0Var.m()), f36861u, h0Var), d2(u0Var.A(), y3.y(androidx.compose.ui.text.style.y.f37086c), h0Var));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.unit.a0, Object> T1(@qd.l a0.a aVar) {
        return f36864x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u0 U0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        n0<androidx.compose.ui.text.style.l, Object> n0Var = f36859s;
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.text.style.y yVar = null;
        androidx.compose.ui.text.style.l lVar = ((Intrinsics.g(obj2, bool) && n0Var == null) || obj2 == null) ? null : (androidx.compose.ui.text.style.l) n0Var.b(obj2);
        Intrinsics.m(lVar);
        int iO = lVar.o();
        Object obj3 = list.get(1);
        n0<androidx.compose.ui.text.style.o, Object> n0Var2 = f36860t;
        androidx.compose.ui.text.style.o oVar = ((Intrinsics.g(obj3, bool) && n0Var2 == null) || obj3 == null) ? null : (androidx.compose.ui.text.style.o) n0Var2.b(obj3);
        Intrinsics.m(oVar);
        int iN = oVar.n();
        Object obj4 = list.get(2);
        a0.a aVar = androidx.compose.ui.unit.a0.f37194b;
        n0<androidx.compose.ui.unit.a0, Object> n0Var3 = f36864x;
        androidx.compose.ui.unit.a0 a0Var = ((Intrinsics.g(obj4, bool) && n0Var3 == null) || obj4 == null) ? null : (androidx.compose.ui.unit.a0) n0Var3.b(obj4);
        Intrinsics.m(a0Var);
        long jW = a0Var.w();
        Object obj5 = list.get(3);
        w.a aVar2 = androidx.compose.ui.text.style.w.f37081c;
        androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.w, Object> d0Var = f36853m;
        androidx.compose.ui.text.style.w wVar = ((!Intrinsics.g(obj5, bool) || (d0Var instanceof n0)) && obj5 != null) ? (androidx.compose.ui.text.style.w) d0Var.b(obj5) : null;
        Object obj6 = list.get(4);
        androidx.compose.runtime.saveable.d0<y0, Object> d0VarW = y3.w(y0.f37159c);
        y0 y0Var = ((!Intrinsics.g(obj6, bool) || (d0VarW instanceof n0)) && obj6 != null) ? (y0) d0VarW.b(obj6) : null;
        Object obj7 = list.get(5);
        j.b bVar = androidx.compose.ui.text.style.j.f37022d;
        androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.j, Object> d0Var2 = C;
        androidx.compose.ui.text.style.j jVar = ((!Intrinsics.g(obj7, bool) || (d0Var2 instanceof n0)) && obj7 != null) ? (androidx.compose.ui.text.style.j) d0Var2.b(obj7) : null;
        Object obj8 = list.get(6);
        androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.g, Object> d0VarX = y3.x(androidx.compose.ui.text.style.g.f36998b);
        androidx.compose.ui.text.style.g gVar = ((!Intrinsics.g(obj8, bool) || (d0VarX instanceof n0)) && obj8 != null) ? (androidx.compose.ui.text.style.g) d0VarX.b(obj8) : null;
        Intrinsics.m(gVar);
        int iQ = gVar.q();
        Object obj9 = list.get(7);
        n0<androidx.compose.ui.text.style.e, Object> n0Var4 = f36861u;
        androidx.compose.ui.text.style.e eVar = ((Intrinsics.g(obj9, bool) && n0Var4 == null) || obj9 == null) ? null : (androidx.compose.ui.text.style.e) n0Var4.b(obj9);
        Intrinsics.m(eVar);
        int iK = eVar.k();
        Object obj10 = list.get(8);
        androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.style.y, Object> d0VarY = y3.y(androidx.compose.ui.text.style.y.f37086c);
        if ((!Intrinsics.g(obj10, bool) || (d0VarY instanceof n0)) && obj10 != null) {
            yVar = (androidx.compose.ui.text.style.y) d0VarY.b(obj10);
        }
        return new u0(iO, iN, jW, wVar, y0Var, jVar, iQ, iK, yVar, (DefaultConstructorMarker) null);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.unit.c0, Object> U1(@qd.l c0.a aVar) {
        return f36865y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object V0(androidx.compose.runtime.saveable.h0 h0Var, h5 h5Var) {
        androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(h5Var.f());
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        return CollectionsKt.t(d2(h2VarN, f36858r, h0Var), d2(o0.g.d(h5Var.h()), f36866z, h0Var), Float.valueOf(h5Var.d()));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<o0.g, Object> V1(@qd.l g.a aVar) {
        return f36866z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h5 W0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        n0<androidx.compose.ui.graphics.h2, Object> n0Var = f36858r;
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.graphics.h2 h2Var = ((Intrinsics.g(obj2, bool) && n0Var == null) || obj2 == null) ? null : (androidx.compose.ui.graphics.h2) n0Var.b(obj2);
        Intrinsics.m(h2Var);
        long jM = h2Var.M();
        Object obj3 = list.get(1);
        n0<o0.g, Object> n0Var2 = f36866z;
        o0.g gVar = ((Intrinsics.g(obj3, bool) && n0Var2 == null) || obj3 == null) ? null : (o0.g) n0Var2.b(obj3);
        Intrinsics.m(gVar);
        long jB = gVar.B();
        Object obj4 = list.get(2);
        Float f10 = obj4 != null ? (Float) obj4 : null;
        Intrinsics.m(f10);
        return new h5(jM, jB, f10.floatValue(), null);
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<z3, Object> W1() {
        return f36849i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object X0(androidx.compose.runtime.saveable.h0 h0Var, z3 z3Var) {
        androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(z3Var.m());
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        n0<androidx.compose.ui.graphics.h2, Object> n0Var = f36858r;
        Object objD2 = d2(h2VarN, n0Var, h0Var);
        androidx.compose.ui.unit.a0 a0VarC = androidx.compose.ui.unit.a0.c(z3Var.q());
        a0.a aVar2 = androidx.compose.ui.unit.a0.f37194b;
        n0<androidx.compose.ui.unit.a0, Object> n0Var2 = f36864x;
        Object objD22 = d2(a0VarC, n0Var2, h0Var);
        androidx.compose.ui.text.font.v0 v0VarT = z3Var.t();
        v0.a aVar3 = androidx.compose.ui.text.font.v0.f36556b;
        Object objD23 = d2(v0VarT, f36854n, h0Var);
        Object objD24 = d2(z3Var.r(), f36862v, h0Var);
        Object objD25 = d2(z3Var.s(), f36863w, h0Var);
        String strP = z3Var.p();
        Object objD26 = d2(androidx.compose.ui.unit.a0.c(z3Var.u()), n0Var2, h0Var);
        Object objD27 = d2(z3Var.k(), f36855o, h0Var);
        Object objD28 = d2(z3Var.A(), f36852l, h0Var);
        a1.e eVarV = z3Var.v();
        e.a aVar4 = a1.e.f39c;
        Object objD29 = d2(eVarV, A, h0Var);
        Object objD210 = d2(androidx.compose.ui.graphics.h2.n(z3Var.j()), n0Var, h0Var);
        Object objD211 = d2(z3Var.y(), f36851k, h0Var);
        h5 h5VarX = z3Var.x();
        h5.a aVar5 = h5.f32536d;
        return CollectionsKt.t(objD2, objD22, objD23, objD24, objD25, -1, strP, objD26, objD27, objD28, objD29, objD210, objD211, d2(h5VarX, f36857q, h0Var));
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<n4, Object> X1() {
        return f36850j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 androidx.compose.ui.text.z3, still in use, count: 2, list:
          (r1v1 androidx.compose.ui.text.z3) from 0x00e3: MOVE (r16v1 androidx.compose.ui.text.z3) = (r1v1 androidx.compose.ui.text.z3) (LINE:228)
          (r1v1 androidx.compose.ui.text.z3) from 0x00db: MOVE (r16v6 androidx.compose.ui.text.z3) = (r1v1 androidx.compose.ui.text.z3) (LINE:220)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final androidx.compose.ui.text.z3 Y0(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.n3.Y0(java.lang.Object):androidx.compose.ui.text.z3");
    }

    @qd.l
    public static final n0<androidx.compose.ui.unit.c0, Object> Y1() {
        return f36865y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Z0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.l lVar) {
        return Integer.valueOf(lVar.o());
    }

    private static /* synthetic */ void Z1() {
    }

    public static Object a0(androidx.compose.runtime.saveable.h0 h0Var, a1.d dVar) {
        return dVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.l a1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return androidx.compose.ui.text.style.l.h(((Integer) obj).intValue());
    }

    public static final <Result> Result a2(Object obj) {
        if (obj == null) {
            return null;
        }
        Intrinsics.P();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object b1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.n nVar) {
        return Integer.valueOf(nVar.e());
    }

    public static final <T extends androidx.compose.runtime.saveable.d0<Original, Saveable>, Original, Saveable, Result> Result b2(Saveable saveable, T t10) {
        if ((Intrinsics.g(saveable, Boolean.FALSE) && !(t10 instanceof n0)) || saveable == null) {
            return null;
        }
        t10.b(saveable);
        Intrinsics.P();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.n c1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return new androidx.compose.ui.text.style.n(((Integer) obj).intValue());
    }

    @qd.m
    public static final <T> T c2(@qd.m T t10) {
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.o oVar) {
        return Integer.valueOf(oVar.n());
    }

    @qd.l
    public static final <T extends androidx.compose.runtime.saveable.d0<Original, Saveable>, Original, Saveable> Object d2(@qd.m Original original, @qd.l T t10, @qd.l androidx.compose.runtime.saveable.h0 h0Var) {
        Object objA;
        return (original == null || (objA = t10.a(h0Var, original)) == null) ? Boolean.FALSE : objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.o e1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return androidx.compose.ui.text.style.o.g(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.u uVar) {
        return CollectionsKt.t(Float.valueOf(uVar.d()), Float.valueOf(uVar.e()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.u g1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
        List list = (List) obj;
        return new androidx.compose.ui.text.style.u(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.w wVar) {
        androidx.compose.ui.unit.a0 a0VarC = androidx.compose.ui.unit.a0.c(wVar.d());
        a0.a aVar = androidx.compose.ui.unit.a0.f37194b;
        n0<androidx.compose.ui.unit.a0, Object> n0Var = f36864x;
        return CollectionsKt.t(d2(a0VarC, n0Var, h0Var), d2(androidx.compose.ui.unit.a0.c(wVar.e()), n0Var, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.w i1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        a0.a aVar = androidx.compose.ui.unit.a0.f37194b;
        n0<androidx.compose.ui.unit.a0, Object> n0Var = f36864x;
        Boolean bool = Boolean.FALSE;
        androidx.compose.ui.unit.a0 a0Var = null;
        androidx.compose.ui.unit.a0 a0Var2 = ((Intrinsics.g(obj2, bool) && n0Var == null) || obj2 == null) ? null : (androidx.compose.ui.unit.a0) n0Var.b(obj2);
        Intrinsics.m(a0Var2);
        long jW = a0Var2.w();
        Object obj3 = list.get(1);
        if ((!Intrinsics.g(obj3, bool) || n0Var != null) && obj3 != null) {
            a0Var = (androidx.compose.ui.unit.a0) n0Var.b(obj3);
        }
        Intrinsics.m(a0Var);
        return new androidx.compose.ui.text.style.w(jW, a0Var.w(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j1(androidx.compose.runtime.saveable.h0 h0Var, n4 n4Var) {
        z3 z3VarD = n4Var.d();
        androidx.compose.runtime.saveable.d0<z3, Object> d0Var = f36849i;
        return CollectionsKt.t(d2(z3VarD, d0Var, h0Var), d2(n4Var.a(), d0Var, h0Var), d2(n4Var.b(), d0Var, h0Var), d2(n4Var.c(), d0Var, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k0(androidx.compose.runtime.saveable.h0 h0Var, f fVar) {
        return CollectionsKt.t(fVar.m(), d2(fVar.d(), f36842b, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n4 k1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        androidx.compose.runtime.saveable.d0<z3, Object> d0Var = f36849i;
        Boolean bool = Boolean.FALSE;
        z3 z3Var = null;
        z3 z3Var2 = ((!Intrinsics.g(obj2, bool) || (d0Var instanceof n0)) && obj2 != null) ? (z3) d0Var.b(obj2) : null;
        Object obj3 = list.get(1);
        z3 z3Var3 = ((!Intrinsics.g(obj3, bool) || (d0Var instanceof n0)) && obj3 != null) ? (z3) d0Var.b(obj3) : null;
        Object obj4 = list.get(2);
        z3 z3Var4 = ((!Intrinsics.g(obj4, bool) || (d0Var instanceof n0)) && obj4 != null) ? (z3) d0Var.b(obj4) : null;
        Object obj5 = list.get(3);
        if ((!Intrinsics.g(obj5, bool) || (d0Var instanceof n0)) && obj5 != null) {
            z3Var = (z3) d0Var.b(obj5);
        }
        return new n4(z3Var2, z3Var3, z3Var4, z3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f l0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(1);
        androidx.compose.runtime.saveable.d0<List<f.e<? extends Object>>, Object> d0Var = f36842b;
        List list2 = ((!Intrinsics.g(obj2, Boolean.FALSE) || (d0Var instanceof n0)) && obj2 != null) ? (List) d0Var.b(obj2) : null;
        Object obj3 = list.get(0);
        String str = obj3 != null ? (String) obj3 : null;
        Intrinsics.m(str);
        return new f((List<? extends f.e<? extends f.a>>) list2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l1(androidx.compose.runtime.saveable.h0 h0Var, t4 t4Var) {
        return CollectionsKt.t(Integer.valueOf((int) (t4Var.r() >> 32)), Integer.valueOf((int) (t4Var.r() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m0(androidx.compose.runtime.saveable.h0 h0Var, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(d2((f.e) list.get(i10), f36843c, h0Var));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t4 m1(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Integer num = obj2 != null ? (Integer) obj2 : null;
        Intrinsics.m(num);
        int iIntValue = num.intValue();
        Object obj3 = list.get(1);
        Integer num2 = obj3 != null ? (Integer) obj3 : null;
        Intrinsics.m(num2);
        return t4.b(u4.b(iIntValue, num2.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = list.get(i10);
            androidx.compose.runtime.saveable.d0<f.e<? extends Object>, Object> d0Var = f36843c;
            f.e eVar = null;
            if ((!Intrinsics.g(obj2, Boolean.FALSE) || (d0Var instanceof n0)) && obj2 != null) {
                eVar = (f.e) d0Var.b(obj2);
            }
            Intrinsics.m(eVar);
            arrayList.add(eVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object n1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.unit.a0 a0Var) {
        androidx.compose.ui.unit.a0.f37194b.getClass();
        return a0Var == null ? false : androidx.compose.ui.unit.a0.j(a0Var.w(), androidx.compose.ui.unit.a0.f37196d) ? Boolean.FALSE : CollectionsKt.t(Float.valueOf(androidx.compose.ui.unit.a0.n(a0Var.w())), d2(androidx.compose.ui.unit.c0.d(androidx.compose.ui.unit.a0.m(a0Var.w())), f36865y, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o0(androidx.compose.runtime.saveable.h0 h0Var, f.e eVar) {
        o oVar;
        Object objD2;
        Object objH = eVar.h();
        if (objH instanceof u0) {
            oVar = o.Paragraph;
        } else if (objH instanceof z3) {
            oVar = o.Span;
        } else if (objH instanceof z4) {
            oVar = o.VerbatimTts;
        } else if (objH instanceof y4) {
            oVar = o.Url;
        } else if (objH instanceof c0.b) {
            oVar = o.Link;
        } else if (objH instanceof c0.a) {
            oVar = o.Clickable;
        } else {
            if (!(objH instanceof c4)) {
                throw new UnsupportedOperationException();
            }
            oVar = o.String;
        }
        switch (d.f36871a[oVar.ordinal()]) {
            case 1:
                Object objH2 = eVar.h();
                Intrinsics.n(objH2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                objD2 = d2((u0) objH2, f36848h, h0Var);
                break;
            case 2:
                Object objH3 = eVar.h();
                Intrinsics.n(objH3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                objD2 = d2((z3) objH3, f36849i, h0Var);
                break;
            case 3:
                Object objH4 = eVar.h();
                Intrinsics.n(objH4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                objD2 = d2((z4) objH4, f36844d, h0Var);
                break;
            case 4:
                Object objH5 = eVar.h();
                Intrinsics.n(objH5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                objD2 = d2((y4) objH5, f36845e, h0Var);
                break;
            case 5:
                Object objH6 = eVar.h();
                Intrinsics.n(objH6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                objD2 = d2((c0.b) objH6, f36846f, h0Var);
                break;
            case 6:
                Object objH7 = eVar.h();
                Intrinsics.n(objH7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                objD2 = d2((c0.a) objH7, f36847g, h0Var);
                break;
            case 7:
                Object objH8 = eVar.h();
                Intrinsics.n(objH8, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                objD2 = ((c4) objH8).h();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.t(oVar, objD2, Integer.valueOf(eVar.i()), Integer.valueOf(eVar.g()), eVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.a0 o1(Object obj) {
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.g(obj, bool)) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            return androidx.compose.ui.unit.a0.c(androidx.compose.ui.unit.a0.f37196d);
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        androidx.compose.ui.unit.c0 c0Var = null;
        Float f10 = obj2 != null ? (Float) obj2 : null;
        Intrinsics.m(f10);
        float fFloatValue = f10.floatValue();
        Object obj3 = list.get(1);
        n0<androidx.compose.ui.unit.c0, Object> n0Var = f36865y;
        if ((!Intrinsics.g(obj3, bool) || n0Var != null) && obj3 != null) {
            c0Var = (androidx.compose.ui.unit.c0) n0Var.b(obj3);
        }
        Intrinsics.m(c0Var);
        return androidx.compose.ui.unit.a0.c(androidx.compose.ui.unit.b0.v(c0Var.j(), fFloatValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f.e p0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        u0 u0Var = null;
        aVar = null;
        c0.a aVar = null;
        bVar = null;
        c0.b bVar = null;
        y4Var = null;
        y4 y4Var = null;
        z4Var = null;
        z4 z4Var = null;
        z3Var = null;
        z3 z3Var = null;
        u0Var = null;
        o oVar = obj2 != null ? (o) obj2 : null;
        Intrinsics.m(oVar);
        Object obj3 = list.get(2);
        Integer num = obj3 != null ? (Integer) obj3 : null;
        Intrinsics.m(num);
        int iIntValue = num.intValue();
        Object obj4 = list.get(3);
        Integer num2 = obj4 != null ? (Integer) obj4 : null;
        Intrinsics.m(num2);
        int iIntValue2 = num2.intValue();
        Object obj5 = list.get(4);
        String str = obj5 != null ? (String) obj5 : null;
        Intrinsics.m(str);
        switch (d.f36871a[oVar.ordinal()]) {
            case 1:
                Object obj6 = list.get(1);
                androidx.compose.runtime.saveable.d0<u0, Object> d0Var = f36848h;
                if ((!Intrinsics.g(obj6, Boolean.FALSE) || (d0Var instanceof n0)) && obj6 != null) {
                    u0Var = (u0) d0Var.b(obj6);
                }
                Intrinsics.m(u0Var);
                return new f.e(u0Var, iIntValue, iIntValue2, str);
            case 2:
                Object obj7 = list.get(1);
                androidx.compose.runtime.saveable.d0<z3, Object> d0Var2 = f36849i;
                if ((!Intrinsics.g(obj7, Boolean.FALSE) || (d0Var2 instanceof n0)) && obj7 != null) {
                    z3Var = (z3) d0Var2.b(obj7);
                }
                Intrinsics.m(z3Var);
                return new f.e(z3Var, iIntValue, iIntValue2, str);
            case 3:
                Object obj8 = list.get(1);
                androidx.compose.runtime.saveable.d0<z4, Object> d0Var3 = f36844d;
                if ((!Intrinsics.g(obj8, Boolean.FALSE) || (d0Var3 instanceof n0)) && obj8 != null) {
                    z4Var = (z4) d0Var3.b(obj8);
                }
                Intrinsics.m(z4Var);
                return new f.e(z4Var, iIntValue, iIntValue2, str);
            case 4:
                Object obj9 = list.get(1);
                androidx.compose.runtime.saveable.d0<y4, Object> d0Var4 = f36845e;
                if ((!Intrinsics.g(obj9, Boolean.FALSE) || (d0Var4 instanceof n0)) && obj9 != null) {
                    y4Var = (y4) d0Var4.b(obj9);
                }
                Intrinsics.m(y4Var);
                return new f.e(y4Var, iIntValue, iIntValue2, str);
            case 5:
                Object obj10 = list.get(1);
                androidx.compose.runtime.saveable.d0<c0.b, Object> d0Var5 = f36846f;
                if ((!Intrinsics.g(obj10, Boolean.FALSE) || (d0Var5 instanceof n0)) && obj10 != null) {
                    bVar = (c0.b) d0Var5.b(obj10);
                }
                Intrinsics.m(bVar);
                return new f.e(bVar, iIntValue, iIntValue2, str);
            case 6:
                Object obj11 = list.get(1);
                androidx.compose.runtime.saveable.d0<c0.a, Object> d0Var6 = f36847g;
                if ((!Intrinsics.g(obj11, Boolean.FALSE) || (d0Var6 instanceof n0)) && obj11 != null) {
                    aVar = (c0.a) d0Var6.b(obj11);
                }
                Intrinsics.m(aVar);
                return new f.e(aVar, iIntValue, iIntValue2, str);
            case 7:
                Object obj12 = list.get(1);
                String str2 = obj12 != null ? (String) obj12 : null;
                Intrinsics.m(str2);
                return new f.e(c4.a(str2), iIntValue, iIntValue2, str);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p1(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.unit.c0 c0Var) {
        long j10 = c0Var.j();
        c0.a aVar = androidx.compose.ui.unit.c0.f37207b;
        aVar.getClass();
        if (androidx.compose.ui.unit.c0.g(j10, androidx.compose.ui.unit.c0.f37210e)) {
            return 0;
        }
        if (androidx.compose.foundation.internal.d.a(aVar, j10)) {
            return 1;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.style.a aVar) {
        return Float.valueOf(aVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.c0 q1(Object obj) {
        if (Intrinsics.g(obj, 0)) {
            androidx.compose.ui.unit.c0.f37207b.getClass();
            return androidx.compose.ui.unit.c0.d(androidx.compose.ui.unit.c0.f37210e);
        }
        if (Intrinsics.g(obj, 1)) {
            androidx.compose.ui.unit.c0.f37207b.getClass();
            return androidx.compose.ui.unit.c0.d(androidx.compose.ui.unit.c0.f37209d);
        }
        androidx.compose.ui.unit.c0.f37207b.getClass();
        return androidx.compose.ui.unit.c0.d(androidx.compose.ui.unit.c0.f37208c);
    }

    public static Object r(androidx.compose.runtime.saveable.h0 h0Var, z4 z4Var) {
        return z4Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.style.a r0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Float");
        return androidx.compose.ui.text.style.a.e(((Float) obj).floatValue());
    }

    private static final Object r1(androidx.compose.runtime.saveable.h0 h0Var, y4 y4Var) {
        return y4Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object s0(androidx.compose.runtime.saveable.h0 h0Var, c0.a aVar) {
        return CollectionsKt.t(aVar.e(), d2(aVar.b(), f36850j, h0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y4 s1(Object obj) {
        String str = obj != null ? (String) obj : null;
        Intrinsics.m(str);
        return new y4(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0.a t0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        String str = obj2 != null ? (String) obj2 : null;
        Intrinsics.m(str);
        Object obj3 = list.get(1);
        androidx.compose.runtime.saveable.d0<n4, Object> d0Var = f36850j;
        return new c0.a(str, ((!Intrinsics.g(obj3, Boolean.FALSE) || (d0Var instanceof n0)) && obj3 != null) ? (n4) d0Var.b(obj3) : null, null);
    }

    private static final Object t1(androidx.compose.runtime.saveable.h0 h0Var, z4 z4Var) {
        return z4Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object u0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.font.q0 q0Var) {
        return Integer.valueOf(q0Var.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z4 u1(Object obj) {
        String str = obj != null ? (String) obj : null;
        Intrinsics.m(str);
        return new z4(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.font.q0 v0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return androidx.compose.ui.text.font.q0.c(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<f, Object> v1() {
        return f36841a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object w0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.font.r0 r0Var) {
        return Integer.valueOf(r0Var.n());
    }

    private static /* synthetic */ void w1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.font.r0 x0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return androidx.compose.ui.text.font.r0.e(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.q0, Object> x1() {
        return f36862v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y0(androidx.compose.runtime.saveable.h0 h0Var, androidx.compose.ui.text.font.v0 v0Var) {
        return Integer.valueOf(v0Var.u());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<androidx.compose.ui.text.font.r0, Object> y1() {
        return f36863w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.font.v0 z0(Object obj) {
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return new androidx.compose.ui.text.font.v0(((Integer) obj).intValue());
    }

    @qd.l
    public static final androidx.compose.runtime.saveable.d0<u0, Object> z1() {
        return f36848h;
    }
}
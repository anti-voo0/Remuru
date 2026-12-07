package com.lzf.easyfloat.data;

import android.view.View;
import androidx.collection.j0;
import androidx.compose.animation.core.r1;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.b;
import com.lzf.easyfloat.interfaces.c;
import com.lzf.easyfloat.interfaces.d;
import com.lzf.easyfloat.interfaces.f;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FloatConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0003\b\u008c\u0001\b\u0086\b\u0018\u00002\u00020\u0001BÕ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'\u0012\b\b\u0002\u0010)\u001a\u00020\b\u0012\b\b\u0002\u0010*\u001a\u00020\b\u0012\b\b\u0002\u0010+\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b6\u00105J\u0010\u00107\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b7\u00105J\u0010\u00108\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b8\u00105J\u0010\u00109\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b9\u00105J\u0010\u0010:\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b:\u00105J\u0010\u0010;\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b?\u00105J\u0010\u0010@\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b@\u00105J\u0010\u0010A\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016HÆ\u0003¢\u0006\u0004\bE\u0010DJ\u0010\u0010F\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bF\u0010BJ\u0010\u0010G\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bG\u0010BJ\u0010\u0010H\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bH\u0010BJ\u0010\u0010I\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bI\u0010BJ\u0012\u0010J\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020%HÆ\u0003¢\u0006\u0004\bR\u0010SJ\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060'HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0010\u0010W\u001a\u00020\bHÀ\u0003¢\u0006\u0004\bV\u00105J\u0010\u0010Y\u001a\u00020\bHÀ\u0003¢\u0006\u0004\bX\u00105J\u0010\u0010Z\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010BJÞ\u0002\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010&\u001a\u00020%2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'2\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020\b2\b\b\u0002\u0010+\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b]\u00103J\u0010\u0010^\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b^\u0010BJ\u001a\u0010`\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b`\u0010aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010b\u001a\u0004\bc\u0010/\"\u0004\bd\u0010eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010f\u001a\u0004\bg\u00101\"\u0004\bh\u0010iR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010j\u001a\u0004\bk\u00103\"\u0004\bl\u0010mR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010n\u001a\u0004\bo\u00105\"\u0004\bp\u0010qR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010n\u001a\u0004\b\n\u00105\"\u0004\br\u0010qR\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010n\u001a\u0004\b\u000b\u00105\"\u0004\bs\u0010qR\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010n\u001a\u0004\b\f\u00105\"\u0004\bt\u0010qR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010n\u001a\u0004\bu\u00105\"\u0004\bv\u0010qR\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010n\u001a\u0004\bw\u00105\"\u0004\bx\u0010qR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010y\u001a\u0004\bz\u0010<\"\u0004\b{\u0010|R#\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b\u0012\u0010}\u001a\u0004\b~\u0010>\"\u0005\b\u007f\u0010\u0080\u0001R$\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0013\u0010n\u001a\u0005\b\u0081\u0001\u00105\"\u0005\b\u0082\u0001\u0010qR$\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0014\u0010n\u001a\u0005\b\u0083\u0001\u00105\"\u0005\b\u0084\u0001\u0010qR&\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010B\"\u0006\b\u0087\u0001\u0010\u0088\u0001R2\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u0010D\"\u0006\b\u008b\u0001\u0010\u008c\u0001R2\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010\u0089\u0001\u001a\u0005\b\u008d\u0001\u0010D\"\u0006\b\u008e\u0001\u0010\u008c\u0001R&\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0085\u0001\u001a\u0005\b\u008f\u0001\u0010B\"\u0006\b\u0090\u0001\u0010\u0088\u0001R&\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001a\u0010\u0085\u0001\u001a\u0005\b\u0091\u0001\u0010B\"\u0006\b\u0092\u0001\u0010\u0088\u0001R&\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001b\u0010\u0085\u0001\u001a\u0005\b\u0093\u0001\u0010B\"\u0006\b\u0094\u0001\u0010\u0088\u0001R&\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u0085\u0001\u001a\u0005\b\u0095\u0001\u0010B\"\u0006\b\u0096\u0001\u0010\u0088\u0001R(\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010K\"\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b \u0010\u009b\u0001\u001a\u0005\b\u009c\u0001\u0010M\"\u0006\b\u009d\u0001\u0010\u009e\u0001R(\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\"\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010O\"\u0006\b¡\u0001\u0010¢\u0001R(\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b$\u0010£\u0001\u001a\u0005\b¤\u0001\u0010Q\"\u0006\b¥\u0001\u0010¦\u0001R&\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b&\u0010§\u0001\u001a\u0005\b¨\u0001\u0010S\"\u0006\b©\u0001\u0010ª\u0001R\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0006¢\u0006\u000e\n\u0005\b(\u0010«\u0001\u001a\u0005\b¬\u0001\u0010UR$\u0010)\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b)\u0010n\u001a\u0005\b\u00ad\u0001\u00105\"\u0005\b®\u0001\u0010qR$\u0010*\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b*\u0010n\u001a\u0005\b¯\u0001\u00105\"\u0005\b°\u0001\u0010qR&\u0010+\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b+\u0010\u0085\u0001\u001a\u0005\b±\u0001\u0010B\"\u0006\b²\u0001\u0010\u0088\u0001¨\u0006³\u0001"}, d2 = {"Lcom/lzf/easyfloat/data/FloatConfig;", "", "", "layoutId", "Landroid/view/View;", "layoutView", "", "floatTag", "", "dragEnable", "isDrag", "isAnim", "isShow", "hasEditText", "immersionStatusBar", "Ly7/b;", "sidePattern", "Ly7/a;", "showPattern", "widthMatch", "heightMatch", "gravity", "Lkotlin/Pair;", "offsetPair", "locationPair", "leftBorder", "topBorder", "rightBorder", "bottomBorder", "Lcom/lzf/easyfloat/interfaces/f;", "invokeView", "Lcom/lzf/easyfloat/interfaces/d;", "callbacks", "Lcom/lzf/easyfloat/interfaces/a;", "floatCallbacks", "Lcom/lzf/easyfloat/interfaces/c;", "floatAnimator", "Lcom/lzf/easyfloat/interfaces/b;", "displayHeight", "", "filterSet", "filterSelf", "needShow", "layoutChangedGravity", "<init>", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZZLy7/b;Ly7/a;ZZILkotlin/Pair;Lkotlin/Pair;IIIILcom/lzf/easyfloat/interfaces/f;Lcom/lzf/easyfloat/interfaces/d;Lcom/lzf/easyfloat/interfaces/a;Lcom/lzf/easyfloat/interfaces/c;Lcom/lzf/easyfloat/interfaces/b;Ljava/util/Set;ZZI)V", "component1", "()Ljava/lang/Integer;", "component2", "()Landroid/view/View;", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "component6", "component7", "component8", "component9", "component10", "()Ly7/b;", "component11", "()Ly7/a;", "component12", "component13", "component14", "()I", "component15", "()Lkotlin/Pair;", "component16", "component17", "component18", "component19", "component20", "component21", "()Lcom/lzf/easyfloat/interfaces/f;", "component22", "()Lcom/lzf/easyfloat/interfaces/d;", "component23", "()Lcom/lzf/easyfloat/interfaces/a;", "component24", "()Lcom/lzf/easyfloat/interfaces/c;", "component25", "()Lcom/lzf/easyfloat/interfaces/b;", "component26", "()Ljava/util/Set;", "component27$easyfloat_release", "component27", "component28$easyfloat_release", "component28", "component29", "copy", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZZLy7/b;Ly7/a;ZZILkotlin/Pair;Lkotlin/Pair;IIIILcom/lzf/easyfloat/interfaces/f;Lcom/lzf/easyfloat/interfaces/d;Lcom/lzf/easyfloat/interfaces/a;Lcom/lzf/easyfloat/interfaces/c;Lcom/lzf/easyfloat/interfaces/b;Ljava/util/Set;ZZI)Lcom/lzf/easyfloat/data/FloatConfig;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getLayoutId", "setLayoutId", "(Ljava/lang/Integer;)V", "Landroid/view/View;", "getLayoutView", "setLayoutView", "(Landroid/view/View;)V", "Ljava/lang/String;", "getFloatTag", "setFloatTag", "(Ljava/lang/String;)V", "Z", "getDragEnable", "setDragEnable", "(Z)V", "setDrag", "setAnim", "setShow", "getHasEditText", "setHasEditText", "getImmersionStatusBar", "setImmersionStatusBar", "Ly7/b;", "getSidePattern", "setSidePattern", "(Ly7/b;)V", "Ly7/a;", "getShowPattern", "setShowPattern", "(Ly7/a;)V", "getWidthMatch", "setWidthMatch", "getHeightMatch", "setHeightMatch", "I", "getGravity", "setGravity", "(I)V", "Lkotlin/Pair;", "getOffsetPair", "setOffsetPair", "(Lkotlin/Pair;)V", "getLocationPair", "setLocationPair", "getLeftBorder", "setLeftBorder", "getTopBorder", "setTopBorder", "getRightBorder", "setRightBorder", "getBottomBorder", "setBottomBorder", "Lcom/lzf/easyfloat/interfaces/f;", "getInvokeView", "setInvokeView", "(Lcom/lzf/easyfloat/interfaces/f;)V", "Lcom/lzf/easyfloat/interfaces/d;", "getCallbacks", "setCallbacks", "(Lcom/lzf/easyfloat/interfaces/d;)V", "Lcom/lzf/easyfloat/interfaces/a;", "getFloatCallbacks", "setFloatCallbacks", "(Lcom/lzf/easyfloat/interfaces/a;)V", "Lcom/lzf/easyfloat/interfaces/c;", "getFloatAnimator", "setFloatAnimator", "(Lcom/lzf/easyfloat/interfaces/c;)V", "Lcom/lzf/easyfloat/interfaces/b;", "getDisplayHeight", "setDisplayHeight", "(Lcom/lzf/easyfloat/interfaces/b;)V", "Ljava/util/Set;", "getFilterSet", "getFilterSelf$easyfloat_release", "setFilterSelf$easyfloat_release", "getNeedShow$easyfloat_release", "setNeedShow$easyfloat_release", "getLayoutChangedGravity", "setLayoutChangedGravity", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatConfig {
    private int bottomBorder;

    @m
    private d callbacks;

    @l
    private b displayHeight;
    private boolean dragEnable;
    private boolean filterSelf;

    @l
    private final Set<String> filterSet;

    @m
    private c floatAnimator;

    @m
    private a floatCallbacks;

    @m
    private String floatTag;
    private int gravity;
    private boolean hasEditText;
    private boolean heightMatch;
    private boolean immersionStatusBar;

    @m
    private f invokeView;
    private boolean isAnim;
    private boolean isDrag;
    private boolean isShow;
    private int layoutChangedGravity;

    @m
    private Integer layoutId;

    @m
    private View layoutView;
    private int leftBorder;

    @l
    private Pair<Integer, Integer> locationPair;
    private boolean needShow;

    @l
    private Pair<Integer, Integer> offsetPair;
    private int rightBorder;

    @l
    private y7.a showPattern;

    @l
    private y7.b sidePattern;
    private int topBorder;
    private boolean widthMatch;

    public FloatConfig() {
        this(null, null, null, false, false, false, false, false, false, null, null, false, false, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, false, 0, 536870911, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FloatConfig copy$default(FloatConfig floatConfig, Integer num, View view, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, y7.b bVar, y7.a aVar, boolean z16, boolean z17, int i10, Pair pair, Pair pair2, int i11, int i12, int i13, int i14, f fVar, d dVar, a aVar2, c cVar, b bVar2, Set set, boolean z18, boolean z19, int i15, int i16, Object obj) {
        int i17;
        boolean z20;
        Integer num2 = (i16 & 1) != 0 ? floatConfig.layoutId : num;
        View view2 = (i16 & 2) != 0 ? floatConfig.layoutView : view;
        String str2 = (i16 & 4) != 0 ? floatConfig.floatTag : str;
        boolean z21 = (i16 & 8) != 0 ? floatConfig.dragEnable : z10;
        boolean z22 = (i16 & 16) != 0 ? floatConfig.isDrag : z11;
        boolean z23 = (i16 & 32) != 0 ? floatConfig.isAnim : z12;
        boolean z24 = (i16 & 64) != 0 ? floatConfig.isShow : z13;
        boolean z25 = (i16 & 128) != 0 ? floatConfig.hasEditText : z14;
        boolean z26 = (i16 & 256) != 0 ? floatConfig.immersionStatusBar : z15;
        y7.b bVar3 = (i16 & 512) != 0 ? floatConfig.sidePattern : bVar;
        y7.a aVar3 = (i16 & 1024) != 0 ? floatConfig.showPattern : aVar;
        boolean z27 = (i16 & 2048) != 0 ? floatConfig.widthMatch : z16;
        boolean z28 = (i16 & 4096) != 0 ? floatConfig.heightMatch : z17;
        int i18 = (i16 & 8192) != 0 ? floatConfig.gravity : i10;
        Integer num3 = num2;
        Pair pair3 = (i16 & 16384) != 0 ? floatConfig.offsetPair : pair;
        Pair pair4 = (i16 & 32768) != 0 ? floatConfig.locationPair : pair2;
        int i19 = (i16 & 65536) != 0 ? floatConfig.leftBorder : i11;
        int i20 = (i16 & 131072) != 0 ? floatConfig.topBorder : i12;
        int i21 = (i16 & 262144) != 0 ? floatConfig.rightBorder : i13;
        int i22 = (i16 & 524288) != 0 ? floatConfig.bottomBorder : i14;
        f fVar2 = (i16 & 1048576) != 0 ? floatConfig.invokeView : fVar;
        d dVar2 = (i16 & 2097152) != 0 ? floatConfig.callbacks : dVar;
        a aVar4 = (i16 & 4194304) != 0 ? floatConfig.floatCallbacks : aVar2;
        c cVar2 = (i16 & 8388608) != 0 ? floatConfig.floatAnimator : cVar;
        b bVar4 = (i16 & 16777216) != 0 ? floatConfig.displayHeight : bVar2;
        Set set2 = (i16 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? floatConfig.filterSet : set;
        boolean z29 = (i16 & 67108864) != 0 ? floatConfig.filterSelf : z18;
        boolean z30 = (i16 & 134217728) != 0 ? floatConfig.needShow : z19;
        if ((i16 & 268435456) != 0) {
            z20 = z30;
            i17 = floatConfig.layoutChangedGravity;
        } else {
            i17 = i15;
            z20 = z30;
        }
        return floatConfig.copy(num3, view2, str2, z21, z22, z23, z24, z25, z26, bVar3, aVar3, z27, z28, i18, pair3, pair4, i19, i20, i21, i22, fVar2, dVar2, aVar4, cVar2, bVar4, set2, z29, z20, i17);
    }

    @m
    public final Integer component1() {
        return this.layoutId;
    }

    @l
    public final y7.b component10() {
        return this.sidePattern;
    }

    @l
    public final y7.a component11() {
        return this.showPattern;
    }

    public final boolean component12() {
        return this.widthMatch;
    }

    public final boolean component13() {
        return this.heightMatch;
    }

    public final int component14() {
        return this.gravity;
    }

    @l
    public final Pair<Integer, Integer> component15() {
        return this.offsetPair;
    }

    @l
    public final Pair<Integer, Integer> component16() {
        return this.locationPair;
    }

    public final int component17() {
        return this.leftBorder;
    }

    public final int component18() {
        return this.topBorder;
    }

    public final int component19() {
        return this.rightBorder;
    }

    @m
    public final View component2() {
        return this.layoutView;
    }

    public final int component20() {
        return this.bottomBorder;
    }

    @m
    public final f component21() {
        return this.invokeView;
    }

    @m
    public final d component22() {
        return this.callbacks;
    }

    @m
    public final a component23() {
        return this.floatCallbacks;
    }

    @m
    public final c component24() {
        return this.floatAnimator;
    }

    @l
    public final b component25() {
        return this.displayHeight;
    }

    @l
    public final Set<String> component26() {
        return this.filterSet;
    }

    public final boolean component27$easyfloat_release() {
        return this.filterSelf;
    }

    public final boolean component28$easyfloat_release() {
        return this.needShow;
    }

    public final int component29() {
        return this.layoutChangedGravity;
    }

    @m
    public final String component3() {
        return this.floatTag;
    }

    public final boolean component4() {
        return this.dragEnable;
    }

    public final boolean component5() {
        return this.isDrag;
    }

    public final boolean component6() {
        return this.isAnim;
    }

    public final boolean component7() {
        return this.isShow;
    }

    public final boolean component8() {
        return this.hasEditText;
    }

    public final boolean component9() {
        return this.immersionStatusBar;
    }

    @l
    public final FloatConfig copy(@m Integer num, @m View view, @m String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @l y7.b sidePattern, @l y7.a showPattern, boolean z16, boolean z17, int i10, @l Pair<Integer, Integer> offsetPair, @l Pair<Integer, Integer> locationPair, int i11, int i12, int i13, int i14, @m f fVar, @m d dVar, @m a aVar, @m c cVar, @l b displayHeight, @l Set<String> filterSet, boolean z18, boolean z19, int i15) {
        Intrinsics.p(sidePattern, "sidePattern");
        Intrinsics.p(showPattern, "showPattern");
        Intrinsics.p(offsetPair, "offsetPair");
        Intrinsics.p(locationPair, "locationPair");
        Intrinsics.p(displayHeight, "displayHeight");
        Intrinsics.p(filterSet, "filterSet");
        return new FloatConfig(num, view, str, z10, z11, z12, z13, z14, z15, sidePattern, showPattern, z16, z17, i10, offsetPair, locationPair, i11, i12, i13, i14, fVar, dVar, aVar, cVar, displayHeight, filterSet, z18, z19, i15);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatConfig)) {
            return false;
        }
        FloatConfig floatConfig = (FloatConfig) obj;
        return Intrinsics.g(this.layoutId, floatConfig.layoutId) && Intrinsics.g(this.layoutView, floatConfig.layoutView) && Intrinsics.g(this.floatTag, floatConfig.floatTag) && this.dragEnable == floatConfig.dragEnable && this.isDrag == floatConfig.isDrag && this.isAnim == floatConfig.isAnim && this.isShow == floatConfig.isShow && this.hasEditText == floatConfig.hasEditText && this.immersionStatusBar == floatConfig.immersionStatusBar && this.sidePattern == floatConfig.sidePattern && this.showPattern == floatConfig.showPattern && this.widthMatch == floatConfig.widthMatch && this.heightMatch == floatConfig.heightMatch && this.gravity == floatConfig.gravity && Intrinsics.g(this.offsetPair, floatConfig.offsetPair) && Intrinsics.g(this.locationPair, floatConfig.locationPair) && this.leftBorder == floatConfig.leftBorder && this.topBorder == floatConfig.topBorder && this.rightBorder == floatConfig.rightBorder && this.bottomBorder == floatConfig.bottomBorder && Intrinsics.g(this.invokeView, floatConfig.invokeView) && Intrinsics.g(this.callbacks, floatConfig.callbacks) && Intrinsics.g(this.floatCallbacks, floatConfig.floatCallbacks) && Intrinsics.g(this.floatAnimator, floatConfig.floatAnimator) && Intrinsics.g(this.displayHeight, floatConfig.displayHeight) && Intrinsics.g(this.filterSet, floatConfig.filterSet) && this.filterSelf == floatConfig.filterSelf && this.needShow == floatConfig.needShow && this.layoutChangedGravity == floatConfig.layoutChangedGravity;
    }

    public final int getBottomBorder() {
        return this.bottomBorder;
    }

    @m
    public final d getCallbacks() {
        return this.callbacks;
    }

    @l
    public final b getDisplayHeight() {
        return this.displayHeight;
    }

    public final boolean getDragEnable() {
        return this.dragEnable;
    }

    public final boolean getFilterSelf$easyfloat_release() {
        return this.filterSelf;
    }

    @l
    public final Set<String> getFilterSet() {
        return this.filterSet;
    }

    @m
    public final c getFloatAnimator() {
        return this.floatAnimator;
    }

    @m
    public final a getFloatCallbacks() {
        return this.floatCallbacks;
    }

    @m
    public final String getFloatTag() {
        return this.floatTag;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final boolean getHasEditText() {
        return this.hasEditText;
    }

    public final boolean getHeightMatch() {
        return this.heightMatch;
    }

    public final boolean getImmersionStatusBar() {
        return this.immersionStatusBar;
    }

    @m
    public final f getInvokeView() {
        return this.invokeView;
    }

    public final int getLayoutChangedGravity() {
        return this.layoutChangedGravity;
    }

    @m
    public final Integer getLayoutId() {
        return this.layoutId;
    }

    @m
    public final View getLayoutView() {
        return this.layoutView;
    }

    public final int getLeftBorder() {
        return this.leftBorder;
    }

    @l
    public final Pair<Integer, Integer> getLocationPair() {
        return this.locationPair;
    }

    public final boolean getNeedShow$easyfloat_release() {
        return this.needShow;
    }

    @l
    public final Pair<Integer, Integer> getOffsetPair() {
        return this.offsetPair;
    }

    public final int getRightBorder() {
        return this.rightBorder;
    }

    @l
    public final y7.a getShowPattern() {
        return this.showPattern;
    }

    @l
    public final y7.b getSidePattern() {
        return this.sidePattern;
    }

    public final int getTopBorder() {
        return this.topBorder;
    }

    public final boolean getWidthMatch() {
        return this.widthMatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25, types: [int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public int hashCode() {
        Integer num = this.layoutId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        View view = this.layoutView;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        String str = this.floatTag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.dragEnable;
        ?? r32 = z10;
        if (z10) {
            r32 = 1;
        }
        int i10 = (iHashCode3 + r32) * 31;
        boolean z11 = this.isDrag;
        ?? r33 = z11;
        if (z11) {
            r33 = 1;
        }
        int i11 = (i10 + r33) * 31;
        boolean z12 = this.isAnim;
        ?? r34 = z12;
        if (z12) {
            r34 = 1;
        }
        int i12 = (i11 + r34) * 31;
        boolean z13 = this.isShow;
        ?? r35 = z13;
        if (z13) {
            r35 = 1;
        }
        int i13 = (i12 + r35) * 31;
        boolean z14 = this.hasEditText;
        ?? r36 = z14;
        if (z14) {
            r36 = 1;
        }
        int i14 = (i13 + r36) * 31;
        boolean z15 = this.immersionStatusBar;
        ?? r37 = z15;
        if (z15) {
            r37 = 1;
        }
        int iHashCode4 = (this.showPattern.hashCode() + ((this.sidePattern.hashCode() + ((i14 + r37) * 31)) * 31)) * 31;
        boolean z16 = this.widthMatch;
        ?? r38 = z16;
        if (z16) {
            r38 = 1;
        }
        int i15 = (iHashCode4 + r38) * 31;
        boolean z17 = this.heightMatch;
        ?? r39 = z17;
        if (z17) {
            r39 = 1;
        }
        int iA = r1.a(this.bottomBorder, r1.a(this.rightBorder, r1.a(this.topBorder, r1.a(this.leftBorder, (this.locationPair.hashCode() + ((this.offsetPair.hashCode() + r1.a(this.gravity, (i15 + r39) * 31, 31)) * 31)) * 31, 31), 31), 31), 31);
        f fVar = this.invokeView;
        int iHashCode5 = (iA + (fVar == null ? 0 : fVar.hashCode())) * 31;
        d dVar = this.callbacks;
        int iHashCode6 = (iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        a aVar = this.floatCallbacks;
        int iHashCode7 = (iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        c cVar = this.floatAnimator;
        int iHashCode8 = (this.filterSet.hashCode() + ((this.displayHeight.hashCode() + ((iHashCode7 + (cVar != null ? cVar.hashCode() : 0)) * 31)) * 31)) * 31;
        boolean z18 = this.filterSelf;
        ?? r12 = z18;
        if (z18) {
            r12 = 1;
        }
        int i16 = (iHashCode8 + r12) * 31;
        boolean z19 = this.needShow;
        return Integer.hashCode(this.layoutChangedGravity) + ((i16 + (z19 ? 1 : z19)) * 31);
    }

    public final boolean isAnim() {
        return this.isAnim;
    }

    public final boolean isDrag() {
        return this.isDrag;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public final void setAnim(boolean z10) {
        this.isAnim = z10;
    }

    public final void setBottomBorder(int i10) {
        this.bottomBorder = i10;
    }

    public final void setCallbacks(@m d dVar) {
        this.callbacks = dVar;
    }

    public final void setDisplayHeight(@l b bVar) {
        Intrinsics.p(bVar, "<set-?>");
        this.displayHeight = bVar;
    }

    public final void setDrag(boolean z10) {
        this.isDrag = z10;
    }

    public final void setDragEnable(boolean z10) {
        this.dragEnable = z10;
    }

    public final void setFilterSelf$easyfloat_release(boolean z10) {
        this.filterSelf = z10;
    }

    public final void setFloatAnimator(@m c cVar) {
        this.floatAnimator = cVar;
    }

    public final void setFloatCallbacks(@m a aVar) {
        this.floatCallbacks = aVar;
    }

    public final void setFloatTag(@m String str) {
        this.floatTag = str;
    }

    public final void setGravity(int i10) {
        this.gravity = i10;
    }

    public final void setHasEditText(boolean z10) {
        this.hasEditText = z10;
    }

    public final void setHeightMatch(boolean z10) {
        this.heightMatch = z10;
    }

    public final void setImmersionStatusBar(boolean z10) {
        this.immersionStatusBar = z10;
    }

    public final void setInvokeView(@m f fVar) {
        this.invokeView = fVar;
    }

    public final void setLayoutChangedGravity(int i10) {
        this.layoutChangedGravity = i10;
    }

    public final void setLayoutId(@m Integer num) {
        this.layoutId = num;
    }

    public final void setLayoutView(@m View view) {
        this.layoutView = view;
    }

    public final void setLeftBorder(int i10) {
        this.leftBorder = i10;
    }

    public final void setLocationPair(@l Pair<Integer, Integer> pair) {
        Intrinsics.p(pair, "<set-?>");
        this.locationPair = pair;
    }

    public final void setNeedShow$easyfloat_release(boolean z10) {
        this.needShow = z10;
    }

    public final void setOffsetPair(@l Pair<Integer, Integer> pair) {
        Intrinsics.p(pair, "<set-?>");
        this.offsetPair = pair;
    }

    public final void setRightBorder(int i10) {
        this.rightBorder = i10;
    }

    public final void setShow(boolean z10) {
        this.isShow = z10;
    }

    public final void setShowPattern(@l y7.a aVar) {
        Intrinsics.p(aVar, "<set-?>");
        this.showPattern = aVar;
    }

    public final void setSidePattern(@l y7.b bVar) {
        Intrinsics.p(bVar, "<set-?>");
        this.sidePattern = bVar;
    }

    public final void setTopBorder(int i10) {
        this.topBorder = i10;
    }

    public final void setWidthMatch(boolean z10) {
        this.widthMatch = z10;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FloatConfig(layoutId=");
        sb2.append(this.layoutId);
        sb2.append(", layoutView=");
        sb2.append(this.layoutView);
        sb2.append(", floatTag=");
        sb2.append((Object) this.floatTag);
        sb2.append(", dragEnable=");
        sb2.append(this.dragEnable);
        sb2.append(", isDrag=");
        sb2.append(this.isDrag);
        sb2.append(", isAnim=");
        sb2.append(this.isAnim);
        sb2.append(", isShow=");
        sb2.append(this.isShow);
        sb2.append(", hasEditText=");
        sb2.append(this.hasEditText);
        sb2.append(", immersionStatusBar=");
        sb2.append(this.immersionStatusBar);
        sb2.append(", sidePattern=");
        sb2.append(this.sidePattern);
        sb2.append(", showPattern=");
        sb2.append(this.showPattern);
        sb2.append(", widthMatch=");
        sb2.append(this.widthMatch);
        sb2.append(", heightMatch=");
        sb2.append(this.heightMatch);
        sb2.append(", gravity=");
        sb2.append(this.gravity);
        sb2.append(", offsetPair=");
        sb2.append(this.offsetPair);
        sb2.append(", locationPair=");
        sb2.append(this.locationPair);
        sb2.append(", leftBorder=");
        sb2.append(this.leftBorder);
        sb2.append(", topBorder=");
        sb2.append(this.topBorder);
        sb2.append(", rightBorder=");
        sb2.append(this.rightBorder);
        sb2.append(", bottomBorder=");
        sb2.append(this.bottomBorder);
        sb2.append(", invokeView=");
        sb2.append(this.invokeView);
        sb2.append(", callbacks=");
        sb2.append(this.callbacks);
        sb2.append(", floatCallbacks=");
        sb2.append(this.floatCallbacks);
        sb2.append(", floatAnimator=");
        sb2.append(this.floatAnimator);
        sb2.append(", displayHeight=");
        sb2.append(this.displayHeight);
        sb2.append(", filterSet=");
        sb2.append(this.filterSet);
        sb2.append(", filterSelf=");
        sb2.append(this.filterSelf);
        sb2.append(", needShow=");
        sb2.append(this.needShow);
        sb2.append(", layoutChangedGravity=");
        return j0.a(sb2, this.layoutChangedGravity, ')');
    }

    public FloatConfig(@m Integer num, @m View view, @m String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @l y7.b sidePattern, @l y7.a showPattern, boolean z16, boolean z17, int i10, @l Pair<Integer, Integer> offsetPair, @l Pair<Integer, Integer> locationPair, int i11, int i12, int i13, int i14, @m f fVar, @m d dVar, @m a aVar, @m c cVar, @l b displayHeight, @l Set<String> filterSet, boolean z18, boolean z19, int i15) {
        Intrinsics.p(sidePattern, "sidePattern");
        Intrinsics.p(showPattern, "showPattern");
        Intrinsics.p(offsetPair, "offsetPair");
        Intrinsics.p(locationPair, "locationPair");
        Intrinsics.p(displayHeight, "displayHeight");
        Intrinsics.p(filterSet, "filterSet");
        this.layoutId = num;
        this.layoutView = view;
        this.floatTag = str;
        this.dragEnable = z10;
        this.isDrag = z11;
        this.isAnim = z12;
        this.isShow = z13;
        this.hasEditText = z14;
        this.immersionStatusBar = z15;
        this.sidePattern = sidePattern;
        this.showPattern = showPattern;
        this.widthMatch = z16;
        this.heightMatch = z17;
        this.gravity = i10;
        this.offsetPair = offsetPair;
        this.locationPair = locationPair;
        this.leftBorder = i11;
        this.topBorder = i12;
        this.rightBorder = i13;
        this.bottomBorder = i14;
        this.invokeView = fVar;
        this.callbacks = dVar;
        this.floatCallbacks = aVar;
        this.floatAnimator = cVar;
        this.displayHeight = displayHeight;
        this.filterSet = filterSet;
        this.filterSelf = z18;
        this.needShow = z19;
        this.layoutChangedGravity = i15;
    }

    public FloatConfig(Integer num, View view, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, y7.b bVar, y7.a aVar, boolean z16, boolean z17, int i10, Pair pair, Pair pair2, int i11, int i12, int i13, int i14, f fVar, d dVar, a aVar2, c cVar, b bVar2, Set set, boolean z18, boolean z19, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        Pair pair3;
        boolean z20;
        Pair pair4;
        Integer num3 = (i16 & 1) != 0 ? null : num;
        View view2 = (i16 & 2) != 0 ? null : view;
        String str2 = (i16 & 4) != 0 ? null : str;
        boolean z21 = (i16 & 8) != 0 ? true : z10;
        boolean z22 = (i16 & 16) != 0 ? false : z11;
        boolean z23 = (i16 & 32) != 0 ? false : z12;
        boolean z24 = (i16 & 64) != 0 ? false : z13;
        boolean z25 = (i16 & 128) != 0 ? false : z14;
        boolean z26 = (i16 & 256) != 0 ? false : z15;
        y7.b bVar3 = (i16 & 512) != 0 ? y7.b.DEFAULT : bVar;
        y7.a aVar3 = (i16 & 1024) != 0 ? y7.a.CURRENT_ACTIVITY : aVar;
        boolean z27 = (i16 & 2048) != 0 ? false : z16;
        boolean z28 = (i16 & 4096) != 0 ? false : z17;
        int i17 = (i16 & 8192) != 0 ? 0 : i10;
        if ((i16 & 16384) != 0) {
            num2 = num3;
            pair3 = new Pair(0, 0);
        } else {
            num2 = num3;
            pair3 = pair;
        }
        if ((i16 & 32768) != 0) {
            z20 = z28;
            pair4 = new Pair(0, 0);
        } else {
            z20 = z28;
            pair4 = pair2;
        }
        this(num2, view2, str2, z21, z22, z23, z24, z25, z26, bVar3, aVar3, z27, z20, i17, pair3, pair4, (i16 & 65536) != 0 ? 0 : i11, (i16 & 131072) != 0 ? -999 : i12, (i16 & 262144) != 0 ? 9999 : i13, (i16 & 524288) == 0 ? i14 : 9999, (i16 & 1048576) != 0 ? null : fVar, (i16 & 2097152) != 0 ? null : dVar, (i16 & 4194304) != 0 ? null : aVar2, (i16 & 8388608) != 0 ? new x7.c() : cVar, (i16 & 16777216) != 0 ? new com.lzf.easyfloat.utils.a() : bVar2, (i16 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? new LinkedHashSet() : set, (i16 & 67108864) != 0 ? false : z18, (i16 & 134217728) != 0 ? true : z19, (i16 & 268435456) != 0 ? 8388659 : i15);
    }
}
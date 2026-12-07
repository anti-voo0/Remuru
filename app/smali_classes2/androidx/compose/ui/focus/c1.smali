.class public final Landroidx/compose/ui/focus/c1;
.super Ljava/lang/Object;
.source "FocusTraversal.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,187:1\n1#2:188\n119#3:189\n119#3:272\n321#4,5:190\n159#4:195\n160#4:200\n161#4,3:204\n164#4:208\n165#4,9:210\n573#4:219\n586#4,12:220\n602#4,2:233\n604#4,17:238\n621#4,8:258\n174#4,6:266\n269#4,6:273\n101#4:279\n102#4,8:284\n586#4,12:292\n602#4,2:305\n604#4,8:310\n612#4,9:321\n621#4,8:333\n111#4,7:341\n57#5,4:196\n57#5,4:280\n1107#6:201\n1085#6,2:202\n1107#6:318\n1085#6,2:319\n519#7:207\n44#7:209\n247#8:232\n247#8:304\n240#9,3:235\n243#9,3:255\n240#9,3:307\n243#9,3:330\n*S KotlinDebug\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n*L\n165#1:189\n184#1:272\n165#1:190,5\n165#1:195\n165#1:200\n165#1:204,3\n165#1:208\n165#1:210,9\n165#1:219\n165#1:220,12\n165#1:233,2\n165#1:238,17\n165#1:258,8\n165#1:266,6\n184#1:273,6\n184#1:279\n184#1:284,8\n184#1:292,12\n184#1:305,2\n184#1:310,8\n184#1:321,9\n184#1:333,8\n184#1:341,7\n165#1:196,4\n184#1:280,4\n165#1:201\n165#1:202,2\n184#1:318\n184#1:319,2\n165#1:207\n165#1:209\n165#1:232\n184#1:304\n165#1:235,3\n165#1:255,3\n184#1:307,3\n184#1:330,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001aC\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0008*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0012\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/ui/focus/z0;",
        "Landroidx/compose/ui/focus/h;",
        "focusDirection",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/focus/k0;",
        "a",
        "(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;)Landroidx/compose/ui/focus/k0;",
        "Lo0/j;",
        "previouslyFocusedRect",
        "Lkotlin/Function1;",
        "",
        "onFound",
        "e",
        "(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;Lo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;",
        "d",
        "(Landroidx/compose/ui/focus/z0;)Lo0/j;",
        "b",
        "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;",
        "c",
        "g",
        "(Landroidx/compose/ui/focus/z0;)Z",
        "isEligibleForFocusSearch",
        "f",
        "activeChild",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFocusTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,187:1\n1#2:188\n119#3:189\n119#3:272\n321#4,5:190\n159#4:195\n160#4:200\n161#4,3:204\n164#4:208\n165#4,9:210\n573#4:219\n586#4,12:220\n602#4,2:233\n604#4,17:238\n621#4,8:258\n174#4,6:266\n269#4,6:273\n101#4:279\n102#4,8:284\n586#4,12:292\n602#4,2:305\n604#4,8:310\n612#4,9:321\n621#4,8:333\n111#4,7:341\n57#5,4:196\n57#5,4:280\n1107#6:201\n1085#6,2:202\n1107#6:318\n1085#6,2:319\n519#7:207\n44#7:209\n247#8:232\n247#8:304\n240#9,3:235\n243#9,3:255\n240#9,3:307\n243#9,3:330\n*S KotlinDebug\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n*L\n165#1:189\n184#1:272\n165#1:190,5\n165#1:195\n165#1:200\n165#1:204,3\n165#1:208\n165#1:210,9\n165#1:219\n165#1:220,12\n165#1:233,2\n165#1:238,17\n165#1:258,8\n165#1:266,6\n184#1:273,6\n184#1:279\n184#1:284,8\n184#1:292,12\n184#1:305,2\n184#1:310,8\n184#1:321,9\n184#1:333,8\n184#1:341,7\n165#1:196,4\n184#1:280,4\n165#1:201\n165#1:202,2\n184#1:318\n184#1:319,2\n165#1:207\n165#1:209\n165#1:232\n184#1:304\n165#1:235,3\n165#1:255,3\n184#1:307,3\n184#1:330,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;)Landroidx/compose/ui/focus/k0;
    .locals 5
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 13
    move-result v1

    .line 14
    if-ne p1, v1, :cond_0

    .line 16
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->F()Landroidx/compose/ui/focus/k0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 26
    move-result v1

    .line 27
    if-ne p1, v1, :cond_1

    .line 29
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->Q()Landroidx/compose/ui/focus/k0;

    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_1
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 39
    move-result v1

    .line 40
    if-ne p1, v1, :cond_2

    .line 42
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->I()Landroidx/compose/ui/focus/k0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_2
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 52
    move-result v1

    .line 53
    if-ne p1, v1, :cond_3

    .line 55
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->L()Landroidx/compose/ui/focus/k0;

    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_3
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x2

    .line 67
    const/4 v3, 0x1

    .line 68
    const/4 v4, 0x0

    .line 69
    if-ne p1, v1, :cond_8

    .line 71
    sget-object p0, Landroidx/compose/ui/focus/c1$a;->a:[I

    .line 73
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 76
    move-result p1

    .line 77
    aget p0, p0, p1

    .line 79
    if-eq p0, v3, :cond_5

    .line 81
    if-ne p0, v2, :cond_4

    .line 83
    move-object p0, v0

    .line 84
    check-cast p0, Landroidx/compose/ui/focus/e0;

    .line 86
    invoke-virtual {p0}, Landroidx/compose/ui/focus/e0;->E()Landroidx/compose/ui/focus/k0;

    .line 89
    move-result-object p0

    .line 90
    goto :goto_0

    .line 91
    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 93
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 96
    throw p0

    .line 97
    :cond_5
    move-object p0, v0

    .line 98
    check-cast p0, Landroidx/compose/ui/focus/e0;

    .line 100
    invoke-virtual {p0}, Landroidx/compose/ui/focus/e0;->B()Landroidx/compose/ui/focus/k0;

    .line 103
    move-result-object p0

    .line 104
    :goto_0
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 106
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 112
    move-result-object p1

    .line 113
    if-ne p0, p1, :cond_6

    .line 115
    goto :goto_1

    .line 116
    :cond_6
    move-object v4, p0

    .line 117
    :goto_1
    if-nez v4, :cond_7

    .line 119
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 121
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->H()Landroidx/compose/ui/focus/k0;

    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_7
    return-object v4

    .line 127
    :cond_8
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 130
    move-result v1

    .line 131
    if-ne p1, v1, :cond_d

    .line 133
    sget-object p0, Landroidx/compose/ui/focus/c1$a;->a:[I

    .line 135
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 138
    move-result p1

    .line 139
    aget p0, p0, p1

    .line 141
    if-eq p0, v3, :cond_a

    .line 143
    if-ne p0, v2, :cond_9

    .line 145
    move-object p0, v0

    .line 146
    check-cast p0, Landroidx/compose/ui/focus/e0;

    .line 148
    invoke-virtual {p0}, Landroidx/compose/ui/focus/e0;->B()Landroidx/compose/ui/focus/k0;

    .line 151
    move-result-object p0

    .line 152
    goto :goto_2

    .line 153
    :cond_9
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 155
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 158
    throw p0

    .line 159
    :cond_a
    move-object p0, v0

    .line 160
    check-cast p0, Landroidx/compose/ui/focus/e0;

    .line 162
    invoke-virtual {p0}, Landroidx/compose/ui/focus/e0;->E()Landroidx/compose/ui/focus/k0;

    .line 165
    move-result-object p0

    .line 166
    :goto_2
    sget-object p1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 168
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 174
    move-result-object p1

    .line 175
    if-ne p0, p1, :cond_b

    .line 177
    goto :goto_3

    .line 178
    :cond_b
    move-object v4, p0

    .line 179
    :goto_3
    if-nez v4, :cond_c

    .line 181
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 183
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->G()Landroidx/compose/ui/focus/k0;

    .line 186
    move-result-object p0

    .line 187
    return-object p0

    .line 188
    :cond_c
    return-object v4

    .line 189
    :cond_d
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 192
    move-result p2

    .line 193
    if-ne p1, p2, :cond_e

    .line 195
    goto :goto_4

    .line 196
    :cond_e
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 199
    move-result p2

    .line 200
    if-ne p1, p2, :cond_12

    .line 202
    :goto_4
    new-instance p2, Landroidx/compose/ui/focus/c;

    .line 204
    invoke-direct {p2, p1, v4}, Landroidx/compose/ui/focus/c;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 207
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 210
    move-result-object p0

    .line 211
    invoke-interface {p0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 214
    move-result-object p0

    .line 215
    invoke-interface {p0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 218
    move-result-object v1

    .line 219
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 222
    move-result v2

    .line 223
    if-ne p1, v2, :cond_f

    .line 225
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 227
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->a0()Lkotlin/jvm/functions/Function1;

    .line 230
    move-result-object p1

    .line 231
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    goto :goto_5

    .line 235
    :cond_f
    check-cast v0, Landroidx/compose/ui/focus/e0;

    .line 237
    invoke-virtual {v0}, Landroidx/compose/ui/focus/e0;->b0()Lkotlin/jvm/functions/Function1;

    .line 240
    move-result-object p1

    .line 241
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    :goto_5
    invoke-virtual {p2}, Landroidx/compose/ui/focus/c;->d()Z

    .line 247
    move-result p1

    .line 248
    if-eqz p1, :cond_10

    .line 250
    sget-object p0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 252
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    invoke-static {}, Landroidx/compose/ui/focus/k0;->a()Landroidx/compose/ui/focus/k0;

    .line 258
    move-result-object p0

    .line 259
    return-object p0

    .line 260
    :cond_10
    invoke-interface {p0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 263
    move-result-object p0

    .line 264
    if-eq v1, p0, :cond_11

    .line 266
    sget-object p0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 268
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    invoke-static {}, Landroidx/compose/ui/focus/k0;->c()Landroidx/compose/ui/focus/k0;

    .line 274
    move-result-object p0

    .line 275
    return-object p0

    .line 276
    :cond_11
    sget-object p0, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 278
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 288
    const-string p1, "invalid FocusDirection"

    .line 290
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 293
    throw p0
.end method

.method public static final b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;
    .locals 1
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "visitAncestors called on an unattached node"

    .line 13
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 23
    move-result-object v0

    .line 24
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 27
    move-result-object p0

    .line 28
    :goto_0
    const/4 v1, 0x0

    .line 29
    if-eqz p0, :cond_b

    .line 31
    invoke-static {p0}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 34
    move-result v2

    .line 35
    and-int/lit16 v2, v2, 0x400

    .line 37
    if-eqz v2, :cond_9

    .line 39
    :goto_1
    if-eqz v0, :cond_9

    .line 41
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 44
    move-result v2

    .line 45
    and-int/lit16 v2, v2, 0x400

    .line 47
    if-eqz v2, :cond_8

    .line 49
    move-object v2, v0

    .line 50
    move-object v3, v1

    .line 51
    :goto_2
    if-eqz v2, :cond_8

    .line 53
    instance-of v4, v2, Landroidx/compose/ui/focus/z0;

    .line 55
    if-eqz v4, :cond_1

    .line 57
    check-cast v2, Landroidx/compose/ui/focus/z0;

    .line 59
    invoke-virtual {v2}, Landroidx/compose/ui/focus/z0;->qc()Landroidx/compose/ui/focus/c0;

    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Landroidx/compose/ui/focus/e0;

    .line 65
    invoke-virtual {v4}, Landroidx/compose/ui/focus/e0;->Z()Z

    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_7

    .line 71
    return-object v2

    .line 72
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 75
    move-result v4

    .line 76
    and-int/lit16 v4, v4, 0x400

    .line 78
    if-eqz v4, :cond_7

    .line 80
    instance-of v4, v2, Landroidx/compose/ui/node/m;

    .line 82
    if-eqz v4, :cond_7

    .line 84
    move-object v4, v2

    .line 85
    check-cast v4, Landroidx/compose/ui/node/m;

    .line 87
    invoke-virtual {v4}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 90
    move-result-object v4

    .line 91
    const/4 v5, 0x0

    .line 92
    move v6, v5

    .line 93
    :goto_3
    const/4 v7, 0x1

    .line 94
    if-eqz v4, :cond_6

    .line 96
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 99
    move-result v8

    .line 100
    and-int/lit16 v8, v8, 0x400

    .line 102
    if-eqz v8, :cond_5

    .line 104
    add-int/lit8 v6, v6, 0x1

    .line 106
    if-ne v6, v7, :cond_2

    .line 108
    move-object v2, v4

    .line 109
    goto :goto_4

    .line 110
    :cond_2
    if-nez v3, :cond_3

    .line 112
    new-instance v3, Landroidx/compose/runtime/collection/d;

    .line 114
    const/16 v7, 0x10

    .line 116
    new-array v7, v7, [Landroidx/compose/ui/g0$d;

    .line 118
    invoke-direct {v3, v7, v5}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 121
    :cond_3
    if-eqz v2, :cond_4

    .line 123
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 126
    move-object v2, v1

    .line 127
    :cond_4
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 130
    :cond_5
    :goto_4
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 133
    move-result-object v4

    .line 134
    goto :goto_3

    .line 135
    :cond_6
    if-ne v6, v7, :cond_7

    .line 137
    goto :goto_2

    .line 138
    :cond_7
    invoke-static {v3}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 141
    move-result-object v2

    .line 142
    goto :goto_2

    .line 143
    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 146
    move-result-object v0

    .line 147
    goto :goto_1

    .line 148
    :cond_9
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_a

    .line 154
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_a

    .line 160
    invoke-virtual {v0}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 163
    move-result-object v0

    .line 164
    goto/16 :goto_0

    .line 166
    :cond_a
    move-object v0, v1

    .line 167
    goto/16 :goto_0

    .line 169
    :cond_b
    return-object v1
.end method

.method public static final d(Landroidx/compose/ui/focus/z0;)Lo0/j;
    .locals 2
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_3

    .line 23
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-nez v0, :cond_2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p0, v0}, Landroidx/compose/ui/focus/z0;->rc(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_3
    :goto_1
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static final e(Landroidx/compose/ui/focus/z0;ILandroidx/compose/ui/unit/x;Lo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
    .locals 3
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/focus/z0;",
            "I",
            "Landroidx/compose/ui/unit/x;",
            "Lo0/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/focus/z0;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 19
    move-result v1

    .line 20
    if-ne p1, v1, :cond_1

    .line 22
    :goto_0
    invoke-static {p0, p1, p4}, Landroidx/compose/ui/focus/g1;->j(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z

    .line 25
    move-result p0

    .line 26
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 37
    move-result v1

    .line 38
    if-ne p1, v1, :cond_2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 47
    move-result v1

    .line 48
    if-ne p1, v1, :cond_3

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 57
    move-result v1

    .line 58
    if-ne p1, v1, :cond_4

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 67
    move-result v1

    .line 68
    if-ne p1, v1, :cond_5

    .line 70
    :goto_1
    invoke-static {p0, p1, p3, p4}, Landroidx/compose/ui/focus/j1;->t(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/ui/focus/h;->b()I

    .line 81
    move-result v1

    .line 82
    const/4 v2, 0x0

    .line 83
    if-ne p1, v1, :cond_9

    .line 85
    sget-object p1, Landroidx/compose/ui/focus/c1$a;->a:[I

    .line 87
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 90
    move-result p2

    .line 91
    aget p1, p1, p2

    .line 93
    const/4 p2, 0x1

    .line 94
    if-eq p1, p2, :cond_7

    .line 96
    const/4 p2, 0x2

    .line 97
    if-ne p1, p2, :cond_6

    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 105
    move-result p1

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 109
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 112
    throw p0

    .line 113
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 119
    move-result p1

    .line 120
    :goto_2
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_8

    .line 126
    invoke-static {p0, p1, p3, p4}, Landroidx/compose/ui/focus/j1;->t(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_8
    return-object v2

    .line 132
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 138
    move-result p2

    .line 139
    if-ne p1, p2, :cond_d

    .line 141
    invoke-static {p0}, Landroidx/compose/ui/focus/c1;->b(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_a

    .line 147
    invoke-static {p1}, Landroidx/compose/ui/focus/c1;->c(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;

    .line 150
    move-result-object v2

    .line 151
    :cond_a
    if-eqz v2, :cond_c

    .line 153
    invoke-virtual {v2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_b

    .line 159
    goto :goto_3

    .line 160
    :cond_b
    invoke-interface {p4, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    move-result-object p0

    .line 164
    check-cast p0, Ljava/lang/Boolean;

    .line 166
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    move-result p0

    .line 170
    goto :goto_4

    .line 171
    :cond_c
    :goto_3
    const/4 p0, 0x0

    .line 172
    :goto_4
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 179
    new-instance p2, Ljava/lang/StringBuilder;

    .line 181
    const-string p3, "Focus search invoked with invalid FocusDirection "

    .line 183
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 186
    invoke-static {p1}, Landroidx/compose/ui/focus/h;->n(I)Ljava/lang/String;

    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 193
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 200
    move-result-object p1

    .line 201
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 204
    throw p0
.end method

.method public static final f(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;
    .locals 9
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto/16 :goto_6

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 24
    const-string v0, "visitChildren called on an unattached node"

    .line 26
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 29
    :cond_1
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 31
    const/16 v2, 0x10

    .line 33
    new-array v3, v2, [Landroidx/compose/ui/g0$d;

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-direct {v0, v3, v4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 46
    move-result-object v3

    .line 47
    if-nez v3, :cond_2

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 52
    move-result-object p0

    .line 53
    invoke-static {v0, p0, v4}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v0, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_3
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_f

    .line 66
    const/4 p0, 0x1

    .line 67
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Landroidx/compose/ui/g0$d;

    .line 73
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->yb()I

    .line 76
    move-result v5

    .line 77
    and-int/lit16 v5, v5, 0x400

    .line 79
    if-nez v5, :cond_4

    .line 81
    invoke-static {v0, v3, v4}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    :goto_1
    if-eqz v3, :cond_3

    .line 87
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 90
    move-result v5

    .line 91
    and-int/lit16 v5, v5, 0x400

    .line 93
    if-eqz v5, :cond_e

    .line 95
    move-object v5, v1

    .line 96
    :goto_2
    if-eqz v3, :cond_3

    .line 98
    instance-of v6, v3, Landroidx/compose/ui/focus/z0;

    .line 100
    if-eqz v6, :cond_7

    .line 102
    check-cast v3, Landroidx/compose/ui/focus/z0;

    .line 104
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 111
    move-result v6

    .line 112
    if-eqz v6, :cond_d

    .line 114
    invoke-virtual {v3}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 117
    move-result-object v6

    .line 118
    sget-object v7, Landroidx/compose/ui/focus/c1$a;->b:[I

    .line 120
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 123
    move-result v6

    .line 124
    aget v6, v7, v6

    .line 126
    if-eq v6, p0, :cond_6

    .line 128
    const/4 v7, 0x2

    .line 129
    if-eq v6, v7, :cond_6

    .line 131
    const/4 v7, 0x3

    .line 132
    if-eq v6, v7, :cond_6

    .line 134
    const/4 v3, 0x4

    .line 135
    if-ne v6, v3, :cond_5

    .line 137
    goto :goto_5

    .line 138
    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 140
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 143
    throw p0

    .line 144
    :cond_6
    return-object v3

    .line 145
    :cond_7
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 148
    move-result v6

    .line 149
    and-int/lit16 v6, v6, 0x400

    .line 151
    if-eqz v6, :cond_d

    .line 153
    instance-of v6, v3, Landroidx/compose/ui/node/m;

    .line 155
    if-eqz v6, :cond_d

    .line 157
    move-object v6, v3

    .line 158
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 160
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 163
    move-result-object v6

    .line 164
    move v7, v4

    .line 165
    :goto_3
    if-eqz v6, :cond_c

    .line 167
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 170
    move-result v8

    .line 171
    and-int/lit16 v8, v8, 0x400

    .line 173
    if-eqz v8, :cond_b

    .line 175
    add-int/lit8 v7, v7, 0x1

    .line 177
    if-ne v7, p0, :cond_8

    .line 179
    move-object v3, v6

    .line 180
    goto :goto_4

    .line 181
    :cond_8
    if-nez v5, :cond_9

    .line 183
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 185
    new-array v8, v2, [Landroidx/compose/ui/g0$d;

    .line 187
    invoke-direct {v5, v8, v4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 190
    :cond_9
    if-eqz v3, :cond_a

    .line 192
    invoke-virtual {v5, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 195
    move-object v3, v1

    .line 196
    :cond_a
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 199
    :cond_b
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 202
    move-result-object v6

    .line 203
    goto :goto_3

    .line 204
    :cond_c
    if-ne v7, p0, :cond_d

    .line 206
    goto :goto_2

    .line 207
    :cond_d
    :goto_5
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 210
    move-result-object v3

    .line 211
    goto :goto_2

    .line 212
    :cond_e
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 215
    move-result-object v3

    .line 216
    goto/16 :goto_1

    .line 218
    :cond_f
    :goto_6
    return-object v1
.end method

.method public static final g(Landroidx/compose/ui/focus/z0;)Z
    .locals 2
    .param p0    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_0

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 35
    move-result p0

    .line 36
    if-ne p0, v1, :cond_0

    .line 38
    return v1

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

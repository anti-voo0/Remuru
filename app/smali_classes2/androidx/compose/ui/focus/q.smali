.class public final Landroidx/compose/ui/focus/q;
.super Ljava/lang/Object;
.source "FocusInvalidationManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusInvalidationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,119:1\n231#2,3:120\n200#2,7:123\n211#2,3:131\n214#2,9:135\n234#2:144\n231#2,3:177\n200#2,7:180\n211#2,3:188\n214#2,9:192\n234#2:201\n1399#3:130\n1270#3:134\n1399#3:187\n1270#3:191\n119#4,9:145\n119#4:168\n55#5:154\n101#6:155\n102#6,8:160\n111#6,7:170\n57#7,4:156\n247#8:169\n*S KotlinDebug\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n*L\n61#1:120,3\n61#1:123,7\n61#1:131,3\n61#1:135,9\n61#1:144\n98#1:177,3\n98#1:180,7\n98#1:188,3\n98#1:192,9\n98#1:201\n61#1:130\n61#1:134\n98#1:187\n98#1:191\n70#1:145,9\n76#1:168\n70#1:154\n69#1:155\n69#1:160,8\n69#1:170,7\n69#1:156,4\n76#1:169\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\nJ\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0019R\u001a\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001bR\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/ui/focus/q;",
        "",
        "Landroidx/compose/ui/focus/y;",
        "focusOwner",
        "Landroidx/compose/ui/node/z1;",
        "owner",
        "<init>",
        "(Landroidx/compose/ui/focus/y;Landroidx/compose/ui/node/z1;)V",
        "",
        "c",
        "()V",
        "d",
        "Landroidx/compose/ui/focus/z0;",
        "node",
        "g",
        "(Landroidx/compose/ui/focus/z0;)V",
        "Landroidx/compose/ui/focus/m;",
        "f",
        "(Landroidx/compose/ui/focus/m;)V",
        "e",
        "",
        "b",
        "()Z",
        "a",
        "Landroidx/compose/ui/focus/y;",
        "Landroidx/compose/ui/node/z1;",
        "Landroidx/collection/s2;",
        "Landroidx/collection/s2;",
        "focusTargetNodes",
        "focusEventNodes",
        "Z",
        "isInvalidationScheduled",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFocusInvalidationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,119:1\n231#2,3:120\n200#2,7:123\n211#2,3:131\n214#2,9:135\n234#2:144\n231#2,3:177\n200#2,7:180\n211#2,3:188\n214#2,9:192\n234#2:201\n1399#3:130\n1270#3:134\n1399#3:187\n1270#3:191\n119#4,9:145\n119#4:168\n55#5:154\n101#6:155\n102#6,8:160\n111#6,7:170\n57#7,4:156\n247#8:169\n*S KotlinDebug\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n*L\n61#1:120,3\n61#1:123,7\n61#1:131,3\n61#1:135,9\n61#1:144\n98#1:177,3\n98#1:180,7\n98#1:188,3\n98#1:192,9\n98#1:201\n61#1:130\n61#1:134\n98#1:187\n98#1:191\n70#1:145,9\n76#1:168\n70#1:154\n69#1:155\n69#1:160,8\n69#1:170,7\n69#1:156,4\n76#1:169\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/focus/y;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/node/z1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Landroidx/compose/ui/focus/z0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Landroidx/compose/ui/focus/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/focus/y;Landroidx/compose/ui/node/z1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/node/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/focus/q;->a:Landroidx/compose/ui/focus/y;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/focus/q;->b:Landroidx/compose/ui/node/z1;

    .line 8
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/focus/q;->c:Landroidx/collection/s2;

    .line 14
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 20
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/focus/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/focus/q;->c()V

    .line 4
    return-void
.end method

.method private final c()V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/focus/q;->a:Landroidx/compose/ui/focus/y;

    .line 5
    invoke-interface {v1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 8
    move-result-object v1

    .line 9
    const-wide/16 v4, 0xff

    .line 11
    const/4 v6, 0x7

    .line 12
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 17
    const/16 v9, 0x8

    .line 19
    const/4 v10, 0x0

    .line 20
    if-nez v1, :cond_3

    .line 22
    iget-object v1, v0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 24
    iget-object v11, v1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 26
    iget-object v1, v1, Landroidx/collection/j3;->a:[J

    .line 28
    array-length v12, v1

    .line 29
    add-int/lit8 v12, v12, -0x2

    .line 31
    if-ltz v12, :cond_10

    .line 33
    move v13, v10

    .line 34
    :goto_0
    aget-wide v14, v1, v13

    .line 36
    const-wide/16 v16, 0x80

    .line 38
    not-long v2, v14

    .line 39
    shl-long/2addr v2, v6

    .line 40
    and-long/2addr v2, v14

    .line 41
    and-long/2addr v2, v7

    .line 42
    cmp-long v2, v2, v7

    .line 44
    if-eqz v2, :cond_2

    .line 46
    sub-int v2, v13, v12

    .line 48
    not-int v2, v2

    .line 49
    ushr-int/lit8 v2, v2, 0x1f

    .line 51
    rsub-int/lit8 v2, v2, 0x8

    .line 53
    move v3, v10

    .line 54
    :goto_1
    if-ge v3, v2, :cond_1

    .line 56
    and-long v18, v14, v4

    .line 58
    cmp-long v18, v18, v16

    .line 60
    if-gez v18, :cond_0

    .line 62
    shl-int/lit8 v18, v13, 0x3

    .line 64
    add-int v18, v18, v3

    .line 66
    aget-object v18, v11, v18

    .line 68
    move-wide/from16 v19, v4

    .line 70
    move-object/from16 v4, v18

    .line 72
    check-cast v4, Landroidx/compose/ui/focus/m;

    .line 74
    sget-object v5, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 76
    invoke-interface {v4, v5}, Landroidx/compose/ui/focus/m;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    move-wide/from16 v19, v4

    .line 82
    :goto_2
    shr-long/2addr v14, v9

    .line 83
    add-int/lit8 v3, v3, 0x1

    .line 85
    move-wide/from16 v4, v19

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    move-wide/from16 v19, v4

    .line 90
    if-ne v2, v9, :cond_10

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    move-wide/from16 v19, v4

    .line 95
    :goto_3
    if-eq v13, v12, :cond_10

    .line 97
    add-int/lit8 v13, v13, 0x1

    .line 99
    move-wide/from16 v4, v19

    .line 101
    goto :goto_0

    .line 102
    :cond_3
    move-wide/from16 v19, v4

    .line 104
    const-wide/16 v16, 0x80

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_10

    .line 112
    iget-object v2, v0, Landroidx/compose/ui/focus/q;->c:Landroidx/collection/s2;

    .line 114
    invoke-virtual {v2, v1}, Landroidx/collection/j3;->e(Ljava/lang/Object;)Z

    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_4

    .line 120
    invoke-virtual {v1}, Landroidx/compose/ui/focus/z0;->wc()V

    .line 123
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 134
    move-result v3

    .line 135
    if-nez v3, :cond_5

    .line 137
    const-string v3, "visitAncestors called on an unattached node"

    .line 139
    invoke-static {v3}, Lu0/a;->i(Ljava/lang/String;)V

    .line 142
    :cond_5
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 145
    move-result-object v3

    .line 146
    invoke-static {v1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 149
    move-result-object v1

    .line 150
    move v4, v10

    .line 151
    :goto_4
    if-eqz v1, :cond_c

    .line 153
    invoke-static {v1}, Landroidx/compose/ui/focus/a;->a(Landroidx/compose/ui/node/l0;)I

    .line 156
    move-result v5

    .line 157
    and-int/lit16 v5, v5, 0x1400

    .line 159
    if-eqz v5, :cond_a

    .line 161
    :goto_5
    if-eqz v3, :cond_a

    .line 163
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 166
    move-result v5

    .line 167
    and-int/lit16 v5, v5, 0x1400

    .line 169
    if-eqz v5, :cond_9

    .line 171
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 174
    move-result v5

    .line 175
    and-int/lit16 v5, v5, 0x400

    .line 177
    if-eqz v5, :cond_6

    .line 179
    add-int/lit8 v4, v4, 0x1

    .line 181
    :cond_6
    instance-of v5, v3, Landroidx/compose/ui/focus/m;

    .line 183
    if-eqz v5, :cond_9

    .line 185
    iget-object v5, v0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 187
    invoke-virtual {v5, v3}, Landroidx/collection/j3;->e(Ljava/lang/Object;)Z

    .line 190
    move-result v5

    .line 191
    if-nez v5, :cond_7

    .line 193
    goto :goto_7

    .line 194
    :cond_7
    const/4 v5, 0x1

    .line 195
    if-gt v4, v5, :cond_8

    .line 197
    move-object v5, v3

    .line 198
    check-cast v5, Landroidx/compose/ui/focus/m;

    .line 200
    invoke-interface {v5, v2}, Landroidx/compose/ui/focus/m;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 203
    goto :goto_6

    .line 204
    :cond_8
    move-object v5, v3

    .line 205
    check-cast v5, Landroidx/compose/ui/focus/m;

    .line 207
    sget-object v11, Landroidx/compose/ui/focus/w0;->ActiveParent:Landroidx/compose/ui/focus/w0;

    .line 209
    invoke-interface {v5, v11}, Landroidx/compose/ui/focus/m;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 212
    :goto_6
    iget-object v5, v0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 214
    invoke-virtual {v5, v3}, Landroidx/collection/s2;->g0(Ljava/lang/Object;)Z

    .line 217
    :cond_9
    :goto_7
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 220
    move-result-object v3

    .line 221
    goto :goto_5

    .line 222
    :cond_a
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 225
    move-result-object v1

    .line 226
    if-eqz v1, :cond_b

    .line 228
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 231
    move-result-object v3

    .line 232
    if-eqz v3, :cond_b

    .line 234
    invoke-virtual {v3}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 237
    move-result-object v3

    .line 238
    goto :goto_4

    .line 239
    :cond_b
    const/4 v3, 0x0

    .line 240
    goto :goto_4

    .line 241
    :cond_c
    iget-object v1, v0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 243
    iget-object v2, v1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 245
    iget-object v1, v1, Landroidx/collection/j3;->a:[J

    .line 247
    array-length v3, v1

    .line 248
    add-int/lit8 v3, v3, -0x2

    .line 250
    if-ltz v3, :cond_10

    .line 252
    move v4, v10

    .line 253
    :goto_8
    aget-wide v11, v1, v4

    .line 255
    not-long v13, v11

    .line 256
    shl-long/2addr v13, v6

    .line 257
    and-long/2addr v13, v11

    .line 258
    and-long/2addr v13, v7

    .line 259
    cmp-long v5, v13, v7

    .line 261
    if-eqz v5, :cond_f

    .line 263
    sub-int v5, v4, v3

    .line 265
    not-int v5, v5

    .line 266
    ushr-int/lit8 v5, v5, 0x1f

    .line 268
    rsub-int/lit8 v5, v5, 0x8

    .line 270
    move v13, v10

    .line 271
    :goto_9
    if-ge v13, v5, :cond_e

    .line 273
    and-long v14, v11, v19

    .line 275
    cmp-long v14, v14, v16

    .line 277
    if-gez v14, :cond_d

    .line 279
    shl-int/lit8 v14, v4, 0x3

    .line 281
    add-int/2addr v14, v13

    .line 282
    aget-object v14, v2, v14

    .line 284
    check-cast v14, Landroidx/compose/ui/focus/m;

    .line 286
    sget-object v15, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 288
    invoke-interface {v14, v15}, Landroidx/compose/ui/focus/m;->e0(Landroidx/compose/ui/focus/v0;)V

    .line 291
    :cond_d
    shr-long/2addr v11, v9

    .line 292
    add-int/lit8 v13, v13, 0x1

    .line 294
    goto :goto_9

    .line 295
    :cond_e
    if-ne v5, v9, :cond_10

    .line 297
    :cond_f
    if-eq v4, v3, :cond_10

    .line 299
    add-int/lit8 v4, v4, 0x1

    .line 301
    goto :goto_8

    .line 302
    :cond_10
    invoke-direct {v0}, Landroidx/compose/ui/focus/q;->d()V

    .line 305
    iget-object v1, v0, Landroidx/compose/ui/focus/q;->c:Landroidx/collection/s2;

    .line 307
    invoke-virtual {v1}, Landroidx/collection/s2;->L()V

    .line 310
    iget-object v1, v0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 312
    invoke-virtual {v1}, Landroidx/collection/s2;->L()V

    .line 315
    iput-boolean v10, v0, Landroidx/compose/ui/focus/q;->e:Z

    .line 317
    return-void
.end method

.method private final d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->a:Landroidx/compose/ui/focus/y;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->a:Landroidx/compose/ui/focus/y;

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->B()Landroidx/compose/ui/focus/v0;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Landroidx/compose/ui/focus/w0;->Inactive:Landroidx/compose/ui/focus/w0;

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->a:Landroidx/compose/ui/focus/y;

    .line 23
    invoke-interface {v0}, Landroidx/compose/ui/focus/y;->g()V

    .line 26
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/q;->e:Z

    .line 3
    return v0
.end method

.method public final e()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/q;->e:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->b:Landroidx/compose/ui/node/z1;

    .line 7
    new-instance v1, Landroidx/compose/ui/focus/q$a;

    .line 9
    invoke-direct {v1, p0}, Landroidx/compose/ui/focus/q$a;-><init>(Ljava/lang/Object;)V

    .line 12
    invoke-interface {v0, v1}, Landroidx/compose/ui/node/z1;->K0(Lkotlin/jvm/functions/Function0;)V

    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Landroidx/compose/ui/focus/q;->e:Z

    .line 18
    :cond_0
    return-void
.end method

.method public final f(Landroidx/compose/ui/focus/m;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/focus/m;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->d:Landroidx/collection/s2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/focus/q;->e()V

    .line 12
    :cond_0
    return-void
.end method

.method public final g(Landroidx/compose/ui/focus/z0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/focus/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/q;->c:Landroidx/collection/s2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/focus/q;->e()V

    .line 12
    :cond_0
    return-void
.end method

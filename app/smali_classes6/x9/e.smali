.class public final Lx9/e;
.super Ljava/lang/Object;
.source "Type.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Type.kt\ncom/sand/airdroidkid/common/ui/theme/TypeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,109:1\n75#2:110\n*S KotlinDebug\n*F\n+ 1 Type.kt\ncom/sand/airdroidkid/common/ui/theme/TypeKt\n*L\n76#1:110\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0013\u0010\u0008\u001a\u00020\u0003*\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0003*\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\n\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\t\u001a\u0013\u0010\u000c\u001a\u00020\u0003*\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\t\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/material3/ka0;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;",
        "Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "b",
        "(Landroidx/compose/ui/text/v4;JLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;",
        "c",
        "(Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;",
        "d",
        "e",
        "f",
        "Landroidx/compose/ui/text/style/o;",
        "direction",
        "g",
        "(Landroidx/compose/ui/text/v4;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;",
        "common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Type.kt\ncom/sand/airdroidkid/common/ui/theme/TypeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,109:1\n75#2:110\n*S KotlinDebug\n*F\n+ 1 Type.kt\ncom/sand/airdroidkid/common/ui/theme/TypeKt\n*L\n76#1:110\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;
    .locals 48
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x6d5
        key = 0x60f595b9
        startOffset = 0x21e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.theme.createTypography (Type.kt:15)"

    .line 10
    const v2, 0x60f595b9

    .line 13
    move/from16 v3, p1

    .line 15
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 18
    :cond_0
    new-instance v3, Landroidx/compose/material3/ka0;

    .line 20
    new-instance v4, Landroidx/compose/ui/text/v4;

    .line 22
    const/16 v0, 0x1a

    .line 24
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 27
    move-result-wide v7

    .line 28
    const/16 v0, 0x22

    .line 30
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 33
    move-result-wide v26

    .line 34
    const v34, 0xfdfffd

    .line 37
    const/16 v35, 0x0

    .line 39
    const-wide/16 v5, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x0

    .line 45
    const/4 v13, 0x0

    .line 46
    const-wide/16 v14, 0x0

    .line 48
    const/16 v16, 0x0

    .line 50
    const/16 v17, 0x0

    .line 52
    const/16 v18, 0x0

    .line 54
    const-wide/16 v19, 0x0

    .line 56
    const/16 v21, 0x0

    .line 58
    const/16 v22, 0x0

    .line 60
    const/16 v23, 0x0

    .line 62
    const/16 v24, 0x0

    .line 64
    const/16 v25, 0x0

    .line 66
    const/16 v28, 0x0

    .line 68
    const/16 v29, 0x0

    .line 70
    const/16 v30, 0x0

    .line 72
    const/16 v31, 0x0

    .line 74
    const/16 v32, 0x0

    .line 76
    const/16 v33, 0x0

    .line 78
    invoke-direct/range {v4 .. v35}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 81
    new-instance v5, Landroidx/compose/ui/text/v4;

    .line 83
    const/16 v0, 0x16

    .line 85
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 88
    move-result-wide v8

    .line 89
    const/16 v0, 0x1e

    .line 91
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 94
    move-result-wide v27

    .line 95
    const v35, 0xfdfffd

    .line 98
    const/16 v36, 0x0

    .line 100
    const-wide/16 v6, 0x0

    .line 102
    const/4 v14, 0x0

    .line 103
    const-wide/16 v15, 0x0

    .line 105
    const/16 v19, 0x0

    .line 107
    const-wide/16 v20, 0x0

    .line 109
    const/16 v24, 0x0

    .line 111
    const/16 v26, 0x0

    .line 113
    const/16 v31, 0x0

    .line 115
    const/16 v33, 0x0

    .line 117
    const/16 v34, 0x0

    .line 119
    invoke-direct/range {v5 .. v36}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 122
    new-instance v6, Landroidx/compose/ui/text/v4;

    .line 124
    const/16 v0, 0x14

    .line 126
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 129
    move-result-wide v9

    .line 130
    const/16 v0, 0x1c

    .line 132
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 135
    move-result-wide v28

    .line 136
    const v36, 0xfdfffd

    .line 139
    const/16 v37, 0x0

    .line 141
    const-wide/16 v7, 0x0

    .line 143
    const/4 v15, 0x0

    .line 144
    const-wide/16 v16, 0x0

    .line 146
    const/16 v20, 0x0

    .line 148
    const-wide/16 v21, 0x0

    .line 150
    const/16 v25, 0x0

    .line 152
    const/16 v27, 0x0

    .line 154
    const/16 v32, 0x0

    .line 156
    const/16 v34, 0x0

    .line 158
    const/16 v35, 0x0

    .line 160
    invoke-direct/range {v6 .. v37}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 163
    new-instance v7, Landroidx/compose/ui/text/v4;

    .line 165
    const/16 v0, 0x12

    .line 167
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 170
    move-result-wide v10

    .line 171
    const/16 v0, 0x1a

    .line 173
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 176
    move-result-wide v29

    .line 177
    const v37, 0xfdfffd

    .line 180
    const/16 v38, 0x0

    .line 182
    const-wide/16 v8, 0x0

    .line 184
    const/16 v16, 0x0

    .line 186
    const-wide/16 v17, 0x0

    .line 188
    const/16 v21, 0x0

    .line 190
    const-wide/16 v22, 0x0

    .line 192
    const/16 v26, 0x0

    .line 194
    const/16 v28, 0x0

    .line 196
    const/16 v33, 0x0

    .line 198
    const/16 v35, 0x0

    .line 200
    const/16 v36, 0x0

    .line 202
    invoke-direct/range {v7 .. v38}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 205
    new-instance v8, Landroidx/compose/ui/text/v4;

    .line 207
    const/16 v0, 0x12

    .line 209
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 212
    move-result-wide v11

    .line 213
    const/16 v0, 0x1a

    .line 215
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 218
    move-result-wide v30

    .line 219
    const v38, 0xfdfffd

    .line 222
    const/16 v39, 0x0

    .line 224
    const-wide/16 v9, 0x0

    .line 226
    const/16 v17, 0x0

    .line 228
    const-wide/16 v18, 0x0

    .line 230
    const/16 v22, 0x0

    .line 232
    const-wide/16 v23, 0x0

    .line 234
    const/16 v27, 0x0

    .line 236
    const/16 v29, 0x0

    .line 238
    const/16 v34, 0x0

    .line 240
    const/16 v36, 0x0

    .line 242
    const/16 v37, 0x0

    .line 244
    invoke-direct/range {v8 .. v39}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 247
    new-instance v9, Landroidx/compose/ui/text/v4;

    .line 249
    const/16 v0, 0x10

    .line 251
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 254
    move-result-wide v12

    .line 255
    const/16 v0, 0x18

    .line 257
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 260
    move-result-wide v31

    .line 261
    const v39, 0xfdfffd

    .line 264
    const/16 v40, 0x0

    .line 266
    const-wide/16 v10, 0x0

    .line 268
    const/16 v18, 0x0

    .line 270
    const-wide/16 v19, 0x0

    .line 272
    const/16 v23, 0x0

    .line 274
    const-wide/16 v24, 0x0

    .line 276
    const/16 v28, 0x0

    .line 278
    const/16 v30, 0x0

    .line 280
    const/16 v35, 0x0

    .line 282
    const/16 v37, 0x0

    .line 284
    const/16 v38, 0x0

    .line 286
    invoke-direct/range {v9 .. v40}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 289
    new-instance v10, Landroidx/compose/ui/text/v4;

    .line 291
    const/16 v0, 0xf

    .line 293
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 296
    move-result-wide v13

    .line 297
    const/16 v0, 0x16

    .line 299
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 302
    move-result-wide v32

    .line 303
    const v40, 0xfdfffd

    .line 306
    const/16 v41, 0x0

    .line 308
    const-wide/16 v11, 0x0

    .line 310
    const/16 v19, 0x0

    .line 312
    const-wide/16 v20, 0x0

    .line 314
    const/16 v24, 0x0

    .line 316
    const-wide/16 v25, 0x0

    .line 318
    const/16 v29, 0x0

    .line 320
    const/16 v31, 0x0

    .line 322
    const/16 v36, 0x0

    .line 324
    const/16 v38, 0x0

    .line 326
    const/16 v39, 0x0

    .line 328
    invoke-direct/range {v10 .. v41}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 331
    new-instance v11, Landroidx/compose/ui/text/v4;

    .line 333
    const/16 v0, 0xf

    .line 335
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 338
    move-result-wide v14

    .line 339
    const/16 v0, 0x16

    .line 341
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 344
    move-result-wide v33

    .line 345
    const v41, 0xfdfffd

    .line 348
    const/16 v42, 0x0

    .line 350
    const-wide/16 v12, 0x0

    .line 352
    const/16 v20, 0x0

    .line 354
    const-wide/16 v21, 0x0

    .line 356
    const/16 v25, 0x0

    .line 358
    const-wide/16 v26, 0x0

    .line 360
    const/16 v30, 0x0

    .line 362
    const/16 v32, 0x0

    .line 364
    const/16 v37, 0x0

    .line 366
    const/16 v39, 0x0

    .line 368
    const/16 v40, 0x0

    .line 370
    invoke-direct/range {v11 .. v42}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 373
    new-instance v14, Landroidx/compose/ui/text/v4;

    .line 375
    const/16 v0, 0xe

    .line 377
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 380
    move-result-wide v15

    .line 381
    const/16 v0, 0x14

    .line 383
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 386
    move-result-wide v34

    .line 387
    const v42, 0xfdfffd

    .line 390
    const/16 v43, 0x0

    .line 392
    move-object v12, v14

    .line 393
    const-wide/16 v13, 0x0

    .line 395
    const/16 v21, 0x0

    .line 397
    const-wide/16 v22, 0x0

    .line 399
    const/16 v26, 0x0

    .line 401
    const-wide/16 v27, 0x0

    .line 403
    const/16 v31, 0x0

    .line 405
    const/16 v33, 0x0

    .line 407
    const/16 v38, 0x0

    .line 409
    const/16 v40, 0x0

    .line 411
    const/16 v41, 0x0

    .line 413
    invoke-direct/range {v12 .. v43}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 416
    new-instance v15, Landroidx/compose/ui/text/v4;

    .line 418
    const/16 v0, 0xd

    .line 420
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 423
    move-result-wide v16

    .line 424
    const/16 v0, 0x12

    .line 426
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 429
    move-result-wide v35

    .line 430
    const v43, 0xfdfffd

    .line 433
    const/16 v44, 0x0

    .line 435
    move-object v13, v15

    .line 436
    const-wide/16 v14, 0x0

    .line 438
    const/16 v22, 0x0

    .line 440
    const-wide/16 v23, 0x0

    .line 442
    const/16 v27, 0x0

    .line 444
    const-wide/16 v28, 0x0

    .line 446
    const/16 v32, 0x0

    .line 448
    const/16 v34, 0x0

    .line 450
    const/16 v39, 0x0

    .line 452
    const/16 v41, 0x0

    .line 454
    const/16 v42, 0x0

    .line 456
    invoke-direct/range {v13 .. v44}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 459
    new-instance v14, Landroidx/compose/ui/text/v4;

    .line 461
    const/16 v0, 0xd

    .line 463
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 466
    move-result-wide v17

    .line 467
    const/16 v0, 0x12

    .line 469
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 472
    move-result-wide v36

    .line 473
    const v44, 0xfdfffd

    .line 476
    const/16 v45, 0x0

    .line 478
    const-wide/16 v15, 0x0

    .line 480
    const/16 v23, 0x0

    .line 482
    const-wide/16 v24, 0x0

    .line 484
    const/16 v28, 0x0

    .line 486
    const-wide/16 v29, 0x0

    .line 488
    const/16 v33, 0x0

    .line 490
    const/16 v35, 0x0

    .line 492
    const/16 v40, 0x0

    .line 494
    const/16 v42, 0x0

    .line 496
    const/16 v43, 0x0

    .line 498
    invoke-direct/range {v14 .. v45}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 501
    new-instance v15, Landroidx/compose/ui/text/v4;

    .line 503
    const/16 v0, 0xc

    .line 505
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 508
    move-result-wide v18

    .line 509
    const/16 v0, 0x10

    .line 511
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 514
    move-result-wide v37

    .line 515
    const v45, 0xfdfffd

    .line 518
    const/16 v46, 0x0

    .line 520
    const-wide/16 v16, 0x0

    .line 522
    const/16 v24, 0x0

    .line 524
    const-wide/16 v25, 0x0

    .line 526
    const/16 v29, 0x0

    .line 528
    const-wide/16 v30, 0x0

    .line 530
    const/16 v34, 0x0

    .line 532
    const/16 v36, 0x0

    .line 534
    const/16 v41, 0x0

    .line 536
    const/16 v43, 0x0

    .line 538
    const/16 v44, 0x0

    .line 540
    invoke-direct/range {v15 .. v46}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 543
    new-instance v16, Landroidx/compose/ui/text/v4;

    .line 545
    const/16 v0, 0xb

    .line 547
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 550
    move-result-wide v19

    .line 551
    const/16 v0, 0xe

    .line 553
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 556
    move-result-wide v38

    .line 557
    const v46, 0xfdfffd

    .line 560
    const/16 v47, 0x0

    .line 562
    const-wide/16 v17, 0x0

    .line 564
    const/16 v25, 0x0

    .line 566
    const-wide/16 v26, 0x0

    .line 568
    const/16 v30, 0x0

    .line 570
    const-wide/16 v31, 0x0

    .line 572
    const/16 v35, 0x0

    .line 574
    const/16 v37, 0x0

    .line 576
    const/16 v42, 0x0

    .line 578
    const/16 v44, 0x0

    .line 580
    const/16 v45, 0x0

    .line 582
    invoke-direct/range {v16 .. v47}, Landroidx/compose/ui/text/v4;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 585
    const/16 v19, 0x5

    .line 587
    const/16 v20, 0x0

    .line 589
    move-object/from16 v17, v15

    .line 591
    move-object v15, v13

    .line 592
    move-object v13, v11

    .line 593
    move-object v11, v9

    .line 594
    move-object v9, v7

    .line 595
    move-object v7, v5

    .line 596
    move-object v5, v4

    .line 597
    const/4 v4, 0x0

    .line 598
    move-object/from16 v18, v16

    .line 600
    move-object/from16 v16, v14

    .line 602
    move-object v14, v12

    .line 603
    move-object v12, v10

    .line 604
    move-object v10, v8

    .line 605
    move-object v8, v6

    .line 606
    const/4 v6, 0x0

    .line 607
    invoke-direct/range {v3 .. v20}, Landroidx/compose/material3/ka0;-><init>(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 610
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 613
    move-result v0

    .line 614
    if-eqz v0, :cond_1

    .line 616
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 619
    :cond_1
    return-object v3
.end method

.method public static final b(Landroidx/compose/ui/text/v4;JLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 33
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x722
        key = 0x21d77ff
        startOffset = 0x6e3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "$this$setColor"

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, -0x1

    .line 15
    const-string v2, "com.sand.airdroidkid.common.ui.theme.setColor (Type.kt:71)"

    .line 17
    const v3, 0x21d77ff

    .line 20
    move/from16 v4, p4

    .line 22
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    const v31, 0xfffffe

    .line 28
    const/16 v32, 0x0

    .line 30
    const-wide/16 v4, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    const-wide/16 v11, 0x0

    .line 39
    const/4 v13, 0x0

    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v15, 0x0

    .line 42
    const-wide/16 v16, 0x0

    .line 44
    const/16 v18, 0x0

    .line 46
    const/16 v19, 0x0

    .line 48
    const/16 v20, 0x0

    .line 50
    const/16 v21, 0x0

    .line 52
    const/16 v22, 0x0

    .line 54
    const-wide/16 v23, 0x0

    .line 56
    const/16 v25, 0x0

    .line 58
    const/16 v26, 0x0

    .line 60
    const/16 v27, 0x0

    .line 62
    const/16 v28, 0x0

    .line 64
    const/16 v29, 0x0

    .line 66
    const/16 v30, 0x0

    .line 68
    move-wide/from16 v2, p1

    .line 70
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_1

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 83
    :cond_1
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 67
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x8ef
        key = -0x51fcd2a5
        startOffset = 0x730
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "<this>"

    .line 5
    move-object/from16 v3, p0

    .line 7
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    const/4 v2, -0x1

    .line 17
    const-string v4, "com.sand.airdroidkid.common.ui.theme.toBold (Type.kt:74)"

    .line 19
    const v5, -0x51fcd2a5

    .line 22
    move/from16 v6, p2

    .line 24
    invoke-static {v5, v6, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 27
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 30
    move-result-object v2

    .line 31
    move-object/from16 v4, p1

    .line 33
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Landroid/content/Context;

    .line 39
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    move-result-object v4

    .line 43
    const-string v5, "com.sand.airdroidkids"

    .line 45
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 51
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 54
    move-result-object v2

    .line 55
    const-string v4, "com.sand.airdroidkidp"

    .line 57
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 63
    goto/16 :goto_0

    .line 65
    :cond_1
    sget v4, Lcom/sand/airdroidkid/common/f$i;->c:I

    .line 67
    const/16 v8, 0xe

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/text/font/j0;->f(ILandroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/ui/text/font/x;

    .line 76
    move-result-object v2

    .line 77
    new-array v1, v1, [Landroidx/compose/ui/text/font/x;

    .line 79
    aput-object v2, v1, v0

    .line 81
    invoke-static {v1}, Landroidx/compose/ui/text/font/z;->c([Landroidx/compose/ui/text/font/x;)Landroidx/compose/ui/text/font/y;

    .line 84
    move-result-object v11

    .line 85
    const v33, 0xffffdf

    .line 88
    const/16 v34, 0x0

    .line 90
    const-wide/16 v4, 0x0

    .line 92
    const-wide/16 v6, 0x0

    .line 94
    const/4 v8, 0x0

    .line 95
    const/4 v10, 0x0

    .line 96
    const/4 v12, 0x0

    .line 97
    const-wide/16 v13, 0x0

    .line 99
    const/4 v15, 0x0

    .line 100
    const/16 v16, 0x0

    .line 102
    const/16 v17, 0x0

    .line 104
    const-wide/16 v18, 0x0

    .line 106
    const/16 v20, 0x0

    .line 108
    const/16 v21, 0x0

    .line 110
    const/16 v22, 0x0

    .line 112
    const/16 v23, 0x0

    .line 114
    const/16 v24, 0x0

    .line 116
    const-wide/16 v25, 0x0

    .line 118
    const/16 v27, 0x0

    .line 120
    const/16 v28, 0x0

    .line 122
    const/16 v29, 0x0

    .line 124
    const/16 v30, 0x0

    .line 126
    const/16 v31, 0x0

    .line 128
    const/16 v32, 0x0

    .line 130
    invoke-static/range {v3 .. v34}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 133
    move-result-object v35

    .line 134
    sget-object v0, Landroidx/compose/ui/text/font/v0;->b:Landroidx/compose/ui/text/font/v0$a;

    .line 136
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    invoke-static {}, Landroidx/compose/ui/text/font/v0;->b()Landroidx/compose/ui/text/font/v0;

    .line 142
    move-result-object v40

    .line 143
    const v65, 0xfffffb

    .line 146
    const/16 v66, 0x0

    .line 148
    const-wide/16 v36, 0x0

    .line 150
    const-wide/16 v38, 0x0

    .line 152
    const/16 v41, 0x0

    .line 154
    const/16 v42, 0x0

    .line 156
    const/16 v43, 0x0

    .line 158
    const/16 v44, 0x0

    .line 160
    const-wide/16 v45, 0x0

    .line 162
    const/16 v47, 0x0

    .line 164
    const/16 v48, 0x0

    .line 166
    const/16 v49, 0x0

    .line 168
    const-wide/16 v50, 0x0

    .line 170
    const/16 v52, 0x0

    .line 172
    const/16 v53, 0x0

    .line 174
    const/16 v54, 0x0

    .line 176
    const/16 v55, 0x0

    .line 178
    const/16 v56, 0x0

    .line 180
    const-wide/16 v57, 0x0

    .line 182
    const/16 v59, 0x0

    .line 184
    const/16 v60, 0x0

    .line 186
    const/16 v61, 0x0

    .line 188
    const/16 v62, 0x0

    .line 190
    const/16 v63, 0x0

    .line 192
    const/16 v64, 0x0

    .line 194
    invoke-static/range {v35 .. v66}, Landroidx/compose/ui/text/v4;->j0(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 197
    move-result-object v0

    .line 198
    goto :goto_1

    .line 199
    :cond_2
    :goto_0
    sget v2, Lcom/sand/airdroidkid/common/f$i;->c:I

    .line 201
    const/16 v6, 0xe

    .line 203
    const/4 v7, 0x0

    .line 204
    const/4 v3, 0x0

    .line 205
    const/4 v4, 0x0

    .line 206
    const/4 v5, 0x0

    .line 207
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/text/font/j0;->f(ILandroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/ui/text/font/x;

    .line 210
    move-result-object v2

    .line 211
    new-array v1, v1, [Landroidx/compose/ui/text/font/x;

    .line 213
    aput-object v2, v1, v0

    .line 215
    invoke-static {v1}, Landroidx/compose/ui/text/font/z;->c([Landroidx/compose/ui/text/font/x;)Landroidx/compose/ui/text/font/y;

    .line 218
    move-result-object v11

    .line 219
    const v33, 0xffffdf

    .line 222
    const/16 v34, 0x0

    .line 224
    const-wide/16 v4, 0x0

    .line 226
    const-wide/16 v6, 0x0

    .line 228
    const/4 v8, 0x0

    .line 229
    const/4 v9, 0x0

    .line 230
    const/4 v10, 0x0

    .line 231
    const/4 v12, 0x0

    .line 232
    const-wide/16 v13, 0x0

    .line 234
    const/4 v15, 0x0

    .line 235
    const/16 v16, 0x0

    .line 237
    const/16 v17, 0x0

    .line 239
    const-wide/16 v18, 0x0

    .line 241
    const/16 v20, 0x0

    .line 243
    const/16 v21, 0x0

    .line 245
    const/16 v22, 0x0

    .line 247
    const/16 v23, 0x0

    .line 249
    const/16 v24, 0x0

    .line 251
    const-wide/16 v25, 0x0

    .line 253
    const/16 v27, 0x0

    .line 255
    const/16 v28, 0x0

    .line 257
    const/16 v29, 0x0

    .line 259
    const/16 v30, 0x0

    .line 261
    const/16 v31, 0x0

    .line 263
    const/16 v32, 0x0

    .line 265
    move-object/from16 v3, p0

    .line 267
    invoke-static/range {v3 .. v34}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 270
    move-result-object v0

    .line 271
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 274
    move-result v1

    .line 275
    if-eqz v1, :cond_3

    .line 277
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 280
    :cond_3
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 33
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x965
        key = -0x182912a4
        startOffset = 0x8fd
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, -0x1

    .line 15
    const-string v2, "com.sand.airdroidkid.common.ui.theme.toFontMedium (Type.kt:88)"

    .line 17
    const v3, -0x182912a4

    .line 20
    move/from16 v4, p2

    .line 22
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    sget v4, Lcom/sand/airdroidkid/common/f$i;->a:I

    .line 27
    const/16 v8, 0xe

    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/text/font/j0;->f(ILandroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/ui/text/font/x;

    .line 36
    move-result-object v0

    .line 37
    const/4 v2, 0x1

    .line 38
    new-array v2, v2, [Landroidx/compose/ui/text/font/x;

    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v0, v2, v3

    .line 43
    invoke-static {v2}, Landroidx/compose/ui/text/font/z;->c([Landroidx/compose/ui/text/font/x;)Landroidx/compose/ui/text/font/y;

    .line 46
    move-result-object v9

    .line 47
    const v31, 0xffffdf

    .line 50
    const/16 v32, 0x0

    .line 52
    const-wide/16 v2, 0x0

    .line 54
    const-wide/16 v4, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v10, 0x0

    .line 60
    const-wide/16 v11, 0x0

    .line 62
    const/4 v13, 0x0

    .line 63
    const/4 v14, 0x0

    .line 64
    const/4 v15, 0x0

    .line 65
    const-wide/16 v16, 0x0

    .line 67
    const/16 v18, 0x0

    .line 69
    const/16 v19, 0x0

    .line 71
    const/16 v20, 0x0

    .line 73
    const/16 v21, 0x0

    .line 75
    const/16 v22, 0x0

    .line 77
    const-wide/16 v23, 0x0

    .line 79
    const/16 v25, 0x0

    .line 81
    const/16 v26, 0x0

    .line 83
    const/16 v27, 0x0

    .line 85
    const/16 v28, 0x0

    .line 87
    const/16 v29, 0x0

    .line 89
    const/16 v30, 0x0

    .line 91
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 94
    move-result-object v0

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_1

    .line 101
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 104
    :cond_1
    return-object v0
.end method

.method public static final e(Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 33
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x9dd
        key = -0x6909fbe7
        startOffset = 0x973
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, -0x1

    .line 15
    const-string v2, "com.sand.airdroidkid.common.ui.theme.toFontRegular (Type.kt:93)"

    .line 17
    const v3, -0x6909fbe7

    .line 20
    move/from16 v4, p2

    .line 22
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    sget v4, Lcom/sand/airdroidkid/common/f$i;->b:I

    .line 27
    const/16 v8, 0xe

    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/text/font/j0;->f(ILandroidx/compose/ui/text/font/v0;IIILjava/lang/Object;)Landroidx/compose/ui/text/font/x;

    .line 36
    move-result-object v0

    .line 37
    const/4 v2, 0x1

    .line 38
    new-array v2, v2, [Landroidx/compose/ui/text/font/x;

    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v0, v2, v3

    .line 43
    invoke-static {v2}, Landroidx/compose/ui/text/font/z;->c([Landroidx/compose/ui/text/font/x;)Landroidx/compose/ui/text/font/y;

    .line 46
    move-result-object v9

    .line 47
    const v31, 0xffffdf

    .line 50
    const/16 v32, 0x0

    .line 52
    const-wide/16 v2, 0x0

    .line 54
    const-wide/16 v4, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v10, 0x0

    .line 60
    const-wide/16 v11, 0x0

    .line 62
    const/4 v13, 0x0

    .line 63
    const/4 v14, 0x0

    .line 64
    const/4 v15, 0x0

    .line 65
    const-wide/16 v16, 0x0

    .line 67
    const/16 v18, 0x0

    .line 69
    const/16 v19, 0x0

    .line 71
    const/16 v20, 0x0

    .line 73
    const/16 v21, 0x0

    .line 75
    const/16 v22, 0x0

    .line 77
    const-wide/16 v23, 0x0

    .line 79
    const/16 v25, 0x0

    .line 81
    const/16 v26, 0x0

    .line 83
    const/16 v27, 0x0

    .line 85
    const/16 v28, 0x0

    .line 87
    const/16 v29, 0x0

    .line 89
    const/16 v30, 0x0

    .line 91
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 94
    move-result-object v0

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_1

    .line 101
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 104
    :cond_1
    return-object v0
.end method

.method public static final f(Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 33
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xa2f
        key = 0x32bd3cae
        startOffset = 0x9eb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, -0x1

    .line 15
    const-string v2, "com.sand.airdroidkid.common.ui.theme.toTextAlign (Type.kt:98)"

    .line 17
    const v3, 0x32bd3cae

    .line 20
    move/from16 v4, p2

    .line 22
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/text/v4;->R()I

    .line 28
    move-result v21

    .line 29
    const v31, 0xff7fff

    .line 32
    const/16 v32, 0x0

    .line 34
    const-wide/16 v2, 0x0

    .line 36
    const-wide/16 v4, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    const-wide/16 v11, 0x0

    .line 45
    const/4 v13, 0x0

    .line 46
    const/4 v14, 0x0

    .line 47
    const/4 v15, 0x0

    .line 48
    const-wide/16 v16, 0x0

    .line 50
    const/16 v18, 0x0

    .line 52
    const/16 v19, 0x0

    .line 54
    const/16 v20, 0x0

    .line 56
    const/16 v22, 0x0

    .line 58
    const-wide/16 v23, 0x0

    .line 60
    const/16 v25, 0x0

    .line 62
    const/16 v26, 0x0

    .line 64
    const/16 v27, 0x0

    .line 66
    const/16 v28, 0x0

    .line 68
    const/16 v29, 0x0

    .line 70
    const/16 v30, 0x0

    .line 72
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 75
    move-result-object v0

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_1

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_1
    return-object v0
.end method

.method public static final g(Landroidx/compose/ui/text/v4;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 33
    .param p0    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xaa1
        key = -0x68116dcc
        startOffset = 0xa3d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "$this$toTextDirection"

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 v0, -0x1

    .line 15
    const-string v2, "com.sand.airdroidkid.common.ui.theme.toTextDirection (Type.kt:103)"

    .line 17
    const v3, -0x68116dcc

    .line 20
    move/from16 v4, p3

    .line 22
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    const v31, 0xfeffff

    .line 28
    const/16 v32, 0x0

    .line 30
    const-wide/16 v2, 0x0

    .line 32
    const-wide/16 v4, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const-wide/16 v11, 0x0

    .line 41
    const/4 v13, 0x0

    .line 42
    const/4 v14, 0x0

    .line 43
    const/4 v15, 0x0

    .line 44
    const-wide/16 v16, 0x0

    .line 46
    const/16 v18, 0x0

    .line 48
    const/16 v19, 0x0

    .line 50
    const/16 v20, 0x0

    .line 52
    const/16 v21, 0x0

    .line 54
    const-wide/16 v23, 0x0

    .line 56
    const/16 v25, 0x0

    .line 58
    const/16 v26, 0x0

    .line 60
    const/16 v27, 0x0

    .line 62
    const/16 v28, 0x0

    .line 64
    const/16 v29, 0x0

    .line 66
    const/16 v30, 0x0

    .line 68
    move/from16 v22, p1

    .line 70
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_1

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 83
    :cond_1
    return-object v0
.end method

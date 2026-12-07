.class public final Landroidx/compose/ui/autofill/f0;
.super Ljava/lang/Object;
.source "PopulateViewStructure.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPopulateViewStructure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,202:1\n357#2,4:203\n329#2,6:207\n339#2,3:214\n342#2,9:218\n361#2:227\n357#2,4:228\n329#2,6:232\n339#2,3:239\n342#2,9:243\n361#2:252\n1399#3:213\n1270#3:217\n1399#3:238\n1270#3:242\n1#4:253\n35#5,5:254\n*S KotlinDebug\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n*L\n76#1:203,4\n76#1:207,6\n76#1:214,3\n76#1:218,9\n76#1:227\n101#1:228,4\n101#1:232,6\n101#1:239,3\n101#1:243,9\n101#1:252\n76#1:213\n76#1:217\n101#1:238\n101#1:242\n175#1:254,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a5\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroid/view/ViewStructure;",
        "Landroidx/compose/ui/semantics/u;",
        "semanticsInfo",
        "Landroid/view/autofill/AutofillId;",
        "rootAutofillId",
        "",
        "packageName",
        "Landroidx/compose/ui/spatial/j;",
        "rectManager",
        "",
        "a",
        "(Landroid/view/ViewStructure;Landroidx/compose/ui/semantics/u;Landroid/view/autofill/AutofillId;Ljava/lang/String;Landroidx/compose/ui/spatial/j;)V",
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
        "SMAP\nPopulateViewStructure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,202:1\n357#2,4:203\n329#2,6:207\n339#2,3:214\n342#2,9:218\n361#2:227\n357#2,4:228\n329#2,6:232\n339#2,3:239\n342#2,9:243\n361#2:252\n1399#3:213\n1270#3:217\n1399#3:238\n1270#3:242\n1#4:253\n35#5,5:254\n*S KotlinDebug\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n*L\n76#1:203,4\n76#1:207,6\n76#1:214,3\n76#1:218,9\n76#1:227\n101#1:228,4\n101#1:232,6\n101#1:239,3\n101#1:243,9\n101#1:252\n76#1:213\n76#1:217\n101#1:238\n101#1:242\n175#1:254,5\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroid/view/ViewStructure;Landroidx/compose/ui/semantics/u;Landroid/view/autofill/AutofillId;Ljava/lang/String;Landroidx/compose/ui/spatial/j;)V
    .locals 38
    .param p0    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/autofill/AutofillId;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/spatial/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 5
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 9
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 12
    move-result-object v4

    .line 13
    const/4 v10, 0x2

    .line 14
    const/16 v13, 0x8

    .line 16
    const-wide/16 v16, 0x80

    .line 18
    if-eqz v4, :cond_16

    .line 20
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_16

    .line 26
    iget-object v6, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 28
    const-wide/16 v18, 0xff

    .line 30
    iget-object v7, v4, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 32
    iget-object v4, v4, Landroidx/collection/h3;->a:[J

    .line 34
    array-length v8, v4

    .line 35
    sub-int/2addr v8, v10

    .line 36
    if-ltz v8, :cond_14

    .line 38
    move/from16 v32, v10

    .line 40
    const/4 v9, 0x0

    .line 41
    const/16 v20, 0x7

    .line 43
    const/16 v21, 0x0

    .line 45
    const/16 v22, 0x0

    .line 47
    const/16 v23, 0x0

    .line 49
    const/16 v24, 0x0

    .line 51
    const/16 v25, 0x0

    .line 53
    const/16 v26, 0x0

    .line 55
    const/16 v27, 0x0

    .line 57
    const/16 v28, 0x0

    .line 59
    const/16 v29, 0x0

    .line 61
    const/16 v30, 0x1

    .line 63
    const/16 v31, 0x0

    .line 65
    const-wide v33, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 70
    :goto_0
    aget-wide v10, v4, v9

    .line 72
    not-long v14, v10

    .line 73
    shl-long v14, v14, v20

    .line 75
    and-long/2addr v14, v10

    .line 76
    and-long v14, v14, v33

    .line 78
    cmp-long v14, v14, v33

    .line 80
    if-eqz v14, :cond_13

    .line 82
    sub-int v14, v9, v8

    .line 84
    not-int v14, v14

    .line 85
    ushr-int/lit8 v14, v14, 0x1f

    .line 87
    rsub-int/lit8 v14, v14, 0x8

    .line 89
    const/4 v15, 0x0

    .line 90
    :goto_1
    if-ge v15, v14, :cond_12

    .line 92
    and-long v35, v10, v18

    .line 94
    cmp-long v35, v35, v16

    .line 96
    if-gez v35, :cond_10

    .line 98
    shl-int/lit8 v35, v9, 0x3

    .line 100
    add-int v35, v35, v15

    .line 102
    aget-object v36, v6, v35

    .line 104
    aget-object v12, v7, v35

    .line 106
    move/from16 v35, v13

    .line 108
    move-object/from16 v13, v36

    .line 110
    check-cast v13, Landroidx/compose/ui/semantics/j0;

    .line 112
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->c()Landroidx/compose/ui/semantics/j0;

    .line 115
    move-result-object v5

    .line 116
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    move-result v5

    .line 120
    if-eqz v5, :cond_0

    .line 122
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType"

    .line 124
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    move-object/from16 v21, v12

    .line 129
    check-cast v21, Landroidx/compose/ui/autofill/x;

    .line 131
    goto :goto_2

    .line 132
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 135
    move-result-object v5

    .line 136
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    move-result v5

    .line 140
    if-eqz v5, :cond_2

    .line 142
    const-string v5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 144
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    check-cast v12, Ljava/util/List;

    .line 149
    invoke-static {v12}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 152
    move-result-object v5

    .line 153
    check-cast v5, Ljava/lang/String;

    .line 155
    if-eqz v5, :cond_1

    .line 157
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    invoke-virtual {v0, v5}, Landroid/view/ViewStructure;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 163
    :cond_1
    :goto_2
    move-object/from16 v37, v2

    .line 165
    goto/16 :goto_3

    .line 167
    :cond_2
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->e()Landroidx/compose/ui/semantics/j0;

    .line 170
    move-result-object v5

    .line 171
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_3

    .line 177
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType"

    .line 179
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    move-object/from16 v26, v12

    .line 184
    check-cast v26, Landroidx/compose/ui/autofill/z;

    .line 186
    goto :goto_2

    .line 187
    :cond_3
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->i()Landroidx/compose/ui/semantics/j0;

    .line 190
    move-result-object v5

    .line 191
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    move-result v5

    .line 195
    if-eqz v5, :cond_4

    .line 197
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData"

    .line 199
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    move-object/from16 v25, v12

    .line 204
    check-cast v25, Landroidx/compose/ui/autofill/i;

    .line 206
    goto :goto_2

    .line 207
    :cond_4
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 210
    move-result-object v5

    .line 211
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 214
    move-result v5

    .line 215
    if-eqz v5, :cond_5

    .line 217
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString"

    .line 219
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    move-object/from16 v24, v12

    .line 224
    check-cast v24, Landroidx/compose/ui/text/f;

    .line 226
    goto :goto_2

    .line 227
    :cond_5
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    .line 230
    move-result-object v5

    .line 231
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    move-result v5

    .line 235
    move-object/from16 v37, v2

    .line 237
    const-string v2, "null cannot be cast to non-null type kotlin.Boolean"

    .line 239
    if-eqz v5, :cond_6

    .line 241
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    check-cast v12, Ljava/lang/Boolean;

    .line 246
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 249
    move-result v2

    .line 250
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setFocused(Z)V

    .line 256
    goto/16 :goto_3

    .line 258
    :cond_6
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->D()Landroidx/compose/ui/semantics/j0;

    .line 261
    move-result-object v5

    .line 262
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 265
    move-result v5

    .line 266
    if-eqz v5, :cond_7

    .line 268
    const-string v2, "null cannot be cast to non-null type kotlin.Int"

    .line 270
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    move-object/from16 v31, v12

    .line 275
    check-cast v31, Ljava/lang/Integer;

    .line 277
    goto/16 :goto_3

    .line 279
    :cond_7
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    .line 282
    move-result-object v5

    .line 283
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_8

    .line 289
    const/16 v29, 0x1

    .line 291
    goto/16 :goto_3

    .line 293
    :cond_8
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->y()Landroidx/compose/ui/semantics/j0;

    .line 296
    move-result-object v5

    .line 297
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    move-result v5

    .line 301
    if-eqz v5, :cond_9

    .line 303
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    check-cast v12, Ljava/lang/Boolean;

    .line 308
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 311
    move-result v30

    .line 312
    goto/16 :goto_3

    .line 314
    :cond_9
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 317
    move-result-object v5

    .line 318
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 321
    move-result v5

    .line 322
    if-eqz v5, :cond_a

    .line 324
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role"

    .line 326
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    move-object/from16 v28, v12

    .line 331
    check-cast v28, Landroidx/compose/ui/semantics/n;

    .line 333
    goto/16 :goto_3

    .line 335
    :cond_a
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    .line 338
    move-result-object v5

    .line 339
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 342
    move-result v5

    .line 343
    if-eqz v5, :cond_b

    .line 345
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 348
    move-object/from16 v27, v12

    .line 350
    check-cast v27, Ljava/lang/Boolean;

    .line 352
    goto :goto_3

    .line 353
    :cond_b
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 356
    move-result-object v2

    .line 357
    invoke-static {v13, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_c

    .line 363
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState"

    .line 365
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    move-object/from16 v23, v12

    .line 370
    check-cast v23, Lx0/a;

    .line 372
    goto :goto_3

    .line 373
    :cond_c
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->m()Landroidx/compose/ui/semantics/j0;

    .line 376
    move-result-object v2

    .line 377
    invoke-static {v13, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 380
    move-result v2

    .line 381
    if-eqz v2, :cond_d

    .line 383
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    const/4 v2, 0x1

    .line 387
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setClickable(Z)V

    .line 390
    goto :goto_3

    .line 391
    :cond_d
    const/4 v2, 0x1

    .line 392
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->p()Landroidx/compose/ui/semantics/j0;

    .line 395
    move-result-object v5

    .line 396
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    move-result v5

    .line 400
    if-eqz v5, :cond_e

    .line 402
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 405
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setLongClickable(Z)V

    .line 408
    goto :goto_3

    .line 409
    :cond_e
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->x()Landroidx/compose/ui/semantics/j0;

    .line 412
    move-result-object v5

    .line 413
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 416
    move-result v5

    .line 417
    if-eqz v5, :cond_f

    .line 419
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 422
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setFocusable(Z)V

    .line 425
    goto :goto_3

    .line 426
    :cond_f
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->D()Landroidx/compose/ui/semantics/j0;

    .line 429
    move-result-object v2

    .line 430
    invoke-static {v13, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 433
    move-result v2

    .line 434
    if-eqz v2, :cond_11

    .line 436
    const/16 v22, 0x1

    .line 438
    goto :goto_3

    .line 439
    :cond_10
    move-object/from16 v37, v2

    .line 441
    move/from16 v35, v13

    .line 443
    :cond_11
    :goto_3
    shr-long v10, v10, v35

    .line 445
    add-int/lit8 v15, v15, 0x1

    .line 447
    move/from16 v13, v35

    .line 449
    move-object/from16 v2, v37

    .line 451
    goto/16 :goto_1

    .line 453
    :cond_12
    move-object/from16 v37, v2

    .line 455
    move v2, v13

    .line 456
    if-ne v14, v2, :cond_15

    .line 458
    goto :goto_4

    .line 459
    :cond_13
    move-object/from16 v37, v2

    .line 461
    :goto_4
    if-eq v9, v8, :cond_15

    .line 463
    add-int/lit8 v9, v9, 0x1

    .line 465
    move-object/from16 v2, v37

    .line 467
    const/16 v13, 0x8

    .line 469
    goto/16 :goto_0

    .line 471
    :cond_14
    move-object/from16 v37, v2

    .line 473
    move/from16 v32, v10

    .line 475
    const/16 v20, 0x7

    .line 477
    const-wide v33, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 482
    const/16 v21, 0x0

    .line 484
    const/16 v22, 0x0

    .line 486
    const/16 v23, 0x0

    .line 488
    const/16 v24, 0x0

    .line 490
    const/16 v25, 0x0

    .line 492
    const/16 v26, 0x0

    .line 494
    const/16 v27, 0x0

    .line 496
    const/16 v28, 0x0

    .line 498
    const/16 v29, 0x0

    .line 500
    const/16 v30, 0x1

    .line 502
    const/16 v31, 0x0

    .line 504
    :cond_15
    move-object/from16 v3, v23

    .line 506
    move/from16 v2, v30

    .line 508
    goto :goto_5

    .line 509
    :cond_16
    move-object/from16 v37, v2

    .line 511
    move/from16 v32, v10

    .line 513
    const-wide/16 v18, 0xff

    .line 515
    const/16 v20, 0x7

    .line 517
    const-wide v33, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 522
    const/4 v2, 0x1

    .line 523
    const/4 v3, 0x0

    .line 524
    const/16 v21, 0x0

    .line 526
    const/16 v22, 0x0

    .line 528
    const/16 v24, 0x0

    .line 530
    const/16 v25, 0x0

    .line 532
    const/16 v26, 0x0

    .line 534
    const/16 v27, 0x0

    .line 536
    const/16 v28, 0x0

    .line 538
    const/16 v29, 0x0

    .line 540
    const/16 v31, 0x0

    .line 542
    :goto_5
    invoke-static/range {p1 .. p1}, Landroidx/compose/ui/semantics/v;->b(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/s;

    .line 545
    move-result-object v4

    .line 546
    if-eqz v4, :cond_1c

    .line 548
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 551
    move-result-object v4

    .line 552
    if-eqz v4, :cond_1c

    .line 554
    iget-object v5, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 556
    iget-object v6, v4, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 558
    iget-object v4, v4, Landroidx/collection/h3;->a:[J

    .line 560
    array-length v7, v4

    .line 561
    add-int/lit8 v7, v7, -0x2

    .line 563
    if-ltz v7, :cond_1c

    .line 565
    const/4 v8, 0x0

    .line 566
    const/4 v9, 0x0

    .line 567
    :goto_6
    aget-wide v10, v4, v8

    .line 569
    not-long v12, v10

    .line 570
    shl-long v12, v12, v20

    .line 572
    and-long/2addr v12, v10

    .line 573
    and-long v12, v12, v33

    .line 575
    cmp-long v12, v12, v33

    .line 577
    if-eqz v12, :cond_1b

    .line 579
    sub-int v12, v8, v7

    .line 581
    not-int v12, v12

    .line 582
    ushr-int/lit8 v12, v12, 0x1f

    .line 584
    const/16 v35, 0x8

    .line 586
    rsub-int/lit8 v13, v12, 0x8

    .line 588
    const/4 v12, 0x0

    .line 589
    :goto_7
    if-ge v12, v13, :cond_1a

    .line 591
    and-long v14, v10, v18

    .line 593
    cmp-long v14, v14, v16

    .line 595
    if-gez v14, :cond_19

    .line 597
    shl-int/lit8 v14, v8, 0x3

    .line 599
    add-int/2addr v14, v12

    .line 600
    aget-object v15, v5, v14

    .line 602
    aget-object v14, v6, v14

    .line 604
    check-cast v15, Landroidx/compose/ui/semantics/j0;

    .line 606
    move/from16 v23, v2

    .line 608
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->f()Landroidx/compose/ui/semantics/j0;

    .line 611
    move-result-object v2

    .line 612
    invoke-static {v15, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 615
    move-result v2

    .line 616
    if-eqz v2, :cond_17

    .line 618
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 621
    const/4 v2, 0x0

    .line 622
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setEnabled(Z)V

    .line 625
    goto :goto_8

    .line 626
    :cond_17
    invoke-virtual/range {v37 .. v37}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 629
    move-result-object v2

    .line 630
    invoke-static {v15, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 633
    move-result v2

    .line 634
    if-eqz v2, :cond_18

    .line 636
    const-string v2, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>"

    .line 638
    invoke-static {v14, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 641
    move-object v9, v14

    .line 642
    check-cast v9, Ljava/util/List;

    .line 644
    :cond_18
    :goto_8
    const/16 v2, 0x8

    .line 646
    goto :goto_9

    .line 647
    :cond_19
    move/from16 v23, v2

    .line 649
    goto :goto_8

    .line 650
    :goto_9
    shr-long/2addr v10, v2

    .line 651
    add-int/lit8 v12, v12, 0x1

    .line 653
    move/from16 v2, v23

    .line 655
    goto :goto_7

    .line 656
    :cond_1a
    move/from16 v23, v2

    .line 658
    const/16 v2, 0x8

    .line 660
    if-ne v13, v2, :cond_1d

    .line 662
    goto :goto_a

    .line 663
    :cond_1b
    move/from16 v23, v2

    .line 665
    const/16 v2, 0x8

    .line 667
    :goto_a
    if-eq v8, v7, :cond_1d

    .line 669
    add-int/lit8 v8, v8, 0x1

    .line 671
    move/from16 v2, v23

    .line 673
    goto :goto_6

    .line 674
    :cond_1c
    move/from16 v23, v2

    .line 676
    const/4 v9, 0x0

    .line 677
    :cond_1d
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 680
    move-result v2

    .line 681
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 684
    move-result-object v2

    .line 685
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/semantics/u;->Y()Landroidx/compose/ui/semantics/u;

    .line 688
    move-result-object v4

    .line 689
    if-nez v4, :cond_1e

    .line 691
    const/4 v2, 0x0

    .line 692
    :cond_1e
    if-eqz v2, :cond_1f

    .line 694
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 697
    move-result v2

    .line 698
    goto :goto_b

    .line 699
    :cond_1f
    const/4 v2, -0x1

    .line 700
    :goto_b
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 703
    move-object/from16 v4, p2

    .line 705
    invoke-virtual {v0, v4, v2}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    .line 708
    move-object/from16 v4, p3

    .line 710
    const/4 v12, 0x0

    .line 711
    invoke-virtual {v0, v2, v4, v12, v12}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 714
    if-eqz v21, :cond_20

    .line 716
    invoke-static/range {v21 .. v21}, Landroidx/compose/ui/autofill/y;->b(Landroidx/compose/ui/autofill/x;)I

    .line 719
    move-result v2

    .line 720
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 723
    move-result-object v14

    .line 724
    goto :goto_c

    .line 725
    :cond_20
    if-eqz v22, :cond_21

    .line 727
    const/16 v36, 0x1

    .line 729
    invoke-static/range {v36 .. v36}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 732
    move-result-object v14

    .line 733
    goto :goto_c

    .line 734
    :cond_21
    if-eqz v3, :cond_22

    .line 736
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 739
    move-result-object v14

    .line 740
    goto :goto_c

    .line 741
    :cond_22
    move-object v14, v12

    .line 742
    :goto_c
    if-eqz v14, :cond_23

    .line 744
    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    .line 747
    move-result v2

    .line 748
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillType(I)V

    .line 751
    :cond_23
    if-eqz v24, :cond_24

    .line 753
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 756
    move-result-object v2

    .line 757
    invoke-virtual {v1, v2}, Landroidx/compose/ui/autofill/k;->d(Ljava/lang/String;)Landroid/view/autofill/AutofillValue;

    .line 760
    move-result-object v2

    .line 761
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    .line 764
    :cond_24
    if-eqz v25, :cond_25

    .line 766
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/ui/autofill/i;->g()Landroid/view/autofill/AutofillValue;

    .line 769
    move-result-object v2

    .line 770
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    .line 773
    :cond_25
    if-eqz v26, :cond_26

    .line 775
    invoke-static/range {v26 .. v26}, Landroidx/compose/ui/autofill/a0;->b(Landroidx/compose/ui/autofill/z;)[Ljava/lang/String;

    .line 778
    move-result-object v2

    .line 779
    if-eqz v2, :cond_26

    .line 781
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setAutofillHints([Ljava/lang/String;)V

    .line 784
    :cond_26
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/spatial/j;->f()Landroidx/compose/ui/spatial/e;

    .line 787
    move-result-object v2

    .line 788
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 791
    move-result v4

    .line 792
    new-instance v5, Landroidx/compose/ui/autofill/f0$a;

    .line 794
    invoke-direct {v5, v1, v0}, Landroidx/compose/ui/autofill/f0$a;-><init>(Landroidx/compose/ui/autofill/k;Landroid/view/ViewStructure;)V

    .line 797
    invoke-virtual {v2, v4, v5}, Landroidx/compose/ui/spatial/e;->G(ILkotlin/jvm/functions/Function4;)Z

    .line 800
    if-eqz v27, :cond_27

    .line 802
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Boolean;->booleanValue()Z

    .line 805
    move-result v1

    .line 806
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setSelected(Z)V

    .line 809
    :cond_27
    if-eqz v3, :cond_29

    .line 811
    const/4 v2, 0x1

    .line 812
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setCheckable(Z)V

    .line 815
    sget-object v1, Lx0/a;->On:Lx0/a;

    .line 817
    if-ne v3, v1, :cond_28

    .line 819
    const/4 v1, 0x1

    .line 820
    goto :goto_d

    .line 821
    :cond_28
    const/4 v1, 0x0

    .line 822
    :goto_d
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setChecked(Z)V

    .line 825
    goto :goto_f

    .line 826
    :cond_29
    if-eqz v27, :cond_2c

    .line 828
    sget-object v1, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 830
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 833
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 836
    move-result v1

    .line 837
    if-nez v28, :cond_2b

    .line 839
    :cond_2a
    const/4 v2, 0x1

    .line 840
    goto :goto_e

    .line 841
    :cond_2b
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/n;->p()I

    .line 844
    move-result v2

    .line 845
    if-ne v2, v1, :cond_2a

    .line 847
    goto :goto_f

    .line 848
    :goto_e
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setCheckable(Z)V

    .line 851
    invoke-virtual/range {v27 .. v27}, Ljava/lang/Boolean;->booleanValue()Z

    .line 854
    move-result v1

    .line 855
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setChecked(Z)V

    .line 858
    :cond_2c
    :goto_f
    sget-object v1, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 860
    invoke-virtual {v1}, Landroidx/compose/ui/autofill/z$a;->t()Landroidx/compose/ui/autofill/z;

    .line 863
    move-result-object v1

    .line 864
    invoke-static {v1}, Landroidx/compose/ui/autofill/a0;->b(Landroidx/compose/ui/autofill/z;)[Ljava/lang/String;

    .line 867
    move-result-object v1

    .line 868
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->jc([Ljava/lang/Object;)Ljava/lang/Object;

    .line 871
    move-result-object v1

    .line 872
    check-cast v1, Ljava/lang/String;

    .line 874
    if-eqz v26, :cond_2e

    .line 876
    invoke-static/range {v26 .. v26}, Landroidx/compose/ui/autofill/a0;->b(Landroidx/compose/ui/autofill/z;)[Ljava/lang/String;

    .line 879
    move-result-object v2

    .line 880
    if-eqz v2, :cond_2e

    .line 882
    invoke-static {v2, v1}, Lkotlin/collections/ArraysKt;->B8([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 885
    move-result v1

    .line 886
    const/4 v2, 0x1

    .line 887
    if-ne v1, v2, :cond_2d

    .line 889
    move v1, v2

    .line 890
    goto :goto_11

    .line 891
    :cond_2d
    :goto_10
    const/4 v1, 0x0

    .line 892
    goto :goto_11

    .line 893
    :cond_2e
    const/4 v2, 0x1

    .line 894
    goto :goto_10

    .line 895
    :goto_11
    if-nez v29, :cond_30

    .line 897
    if-eqz v1, :cond_2f

    .line 899
    goto :goto_12

    .line 900
    :cond_2f
    const/4 v1, 0x0

    .line 901
    goto :goto_13

    .line 902
    :cond_30
    :goto_12
    move v1, v2

    .line 903
    :goto_13
    if-nez v1, :cond_32

    .line 905
    if-eqz v23, :cond_31

    .line 907
    goto :goto_14

    .line 908
    :cond_31
    const/4 v5, 0x0

    .line 909
    goto :goto_15

    .line 910
    :cond_32
    :goto_14
    move v5, v2

    .line 911
    :goto_15
    invoke-virtual {v0, v5}, Landroid/view/ViewStructure;->setDataIsSensitive(Z)V

    .line 914
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/semantics/u;->z0()Z

    .line 917
    move-result v2

    .line 918
    if-eqz v2, :cond_33

    .line 920
    const/4 v2, 0x4

    .line 921
    goto :goto_16

    .line 922
    :cond_33
    const/4 v2, 0x0

    .line 923
    :goto_16
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setVisibility(I)V

    .line 926
    if-eqz v9, :cond_35

    .line 928
    move-object v2, v9

    .line 929
    check-cast v2, Ljava/util/Collection;

    .line 931
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 934
    move-result v2

    .line 935
    const-string v3, ""

    .line 937
    const/4 v15, 0x0

    .line 938
    :goto_17
    if-ge v15, v2, :cond_34

    .line 940
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 943
    move-result-object v4

    .line 944
    check-cast v4, Landroidx/compose/ui/text/f;

    .line 946
    invoke-static {v3}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 949
    move-result-object v3

    .line 950
    invoke-virtual {v4}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 953
    move-result-object v4

    .line 954
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 957
    const/16 v4, 0xa

    .line 959
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 962
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 965
    move-result-object v3

    .line 966
    add-int/lit8 v15, v15, 0x1

    .line 968
    goto :goto_17

    .line 969
    :cond_34
    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    .line 972
    const-string v2, "android.widget.TextView"

    .line 974
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 977
    :cond_35
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/semantics/u;->y0()Ljava/util/List;

    .line 980
    move-result-object v2

    .line 981
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 984
    move-result v2

    .line 985
    if-eqz v2, :cond_36

    .line 987
    if-eqz v28, :cond_36

    .line 989
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/semantics/n;->p()I

    .line 992
    move-result v2

    .line 993
    invoke-static {v2}, Landroidx/compose/ui/platform/t4;->e(I)Ljava/lang/String;

    .line 996
    move-result-object v2

    .line 997
    if-eqz v2, :cond_36

    .line 999
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 1002
    :cond_36
    if-eqz v22, :cond_38

    .line 1004
    const-string v2, "android.widget.EditText"

    .line 1006
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    .line 1009
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1011
    const/16 v3, 0x1c

    .line 1013
    if-lt v2, v3, :cond_37

    .line 1015
    if-eqz v31, :cond_37

    .line 1017
    invoke-virtual/range {v31 .. v31}, Ljava/lang/Number;->intValue()I

    .line 1020
    move-result v2

    .line 1021
    sget-object v3, Landroidx/compose/ui/autofill/o;->a:Landroidx/compose/ui/autofill/o;

    .line 1023
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1026
    invoke-static {v0, v2}, Landroidx/compose/ui/autofill/n;->a(Landroid/view/ViewStructure;I)V

    .line 1029
    :cond_37
    if-eqz v1, :cond_38

    .line 1031
    const/16 v1, 0x81

    .line 1033
    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setInputType(I)V

    .line 1036
    :cond_38
    return-void
.end method

.class public final Landroidx/compose/ui/autofill/f;
.super Ljava/lang/Object;
.source "AndroidAutofill.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n151#2,2:149\n35#2,5:151\n153#2:156\n37#3:157\n36#3,3:158\n27#4:161\n27#4:162\n27#4:163\n27#4:164\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n*L\n101#1:149,2\n101#1:151,5\n101#1:156\n101#1:157\n101#1:158,3\n114#1:161\n115#1:162\n116#1:163\n117#1:164\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0001\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/autofill/b;",
        "Landroid/view/ViewStructure;",
        "root",
        "",
        "b",
        "(Landroidx/compose/ui/autofill/b;Landroid/view/ViewStructure;)V",
        "Landroid/util/SparseArray;",
        "Landroid/view/autofill/AutofillValue;",
        "values",
        "a",
        "(Landroidx/compose/ui/autofill/b;Landroid/util/SparseArray;)V",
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
        "SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n151#2,2:149\n35#2,5:151\n153#2:156\n37#3:157\n36#3,3:158\n27#4:161\n27#4:162\n27#4:163\n27#4:164\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n*L\n101#1:149,2\n101#1:151,5\n101#1:156\n101#1:157\n101#1:158,3\n114#1:161\n115#1:162\n116#1:163\n117#1:164\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/autofill/b;Landroid/util/SparseArray;)V
    .locals 6
    .param p0    # Landroidx/compose/ui/autofill/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/util/SparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/autofill/b;",
            "Landroid/util/SparseArray<",
            "Landroid/view/autofill/AutofillValue;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->d()Landroidx/compose/ui/autofill/u;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/u;->a()Ljava/util/Map;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_5

    .line 23
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroid/view/autofill/AutofillValue;

    .line 33
    sget-object v4, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 35
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->isText()Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 44
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->d()Landroidx/compose/ui/autofill/u;

    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v5, v2, v3}, Landroidx/compose/ui/autofill/u;->b(ILjava/lang/String;)Lkotlin/Unit;

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->isDate()Z

    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_4

    .line 72
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->isList()Z

    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_3

    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-virtual {v3}, Landroid/view/autofill/AutofillValue;->isToggle()Z

    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_2

    .line 90
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance p0, Lkotlin/NotImplementedError;

    .line 95
    const-string p1, "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"

    .line 97
    invoke-direct {p0, p1}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;)V

    .line 100
    throw p0

    .line 101
    :cond_3
    new-instance p0, Lkotlin/NotImplementedError;

    .line 103
    const-string p1, "An operation is not implemented: b/138604541: Add onFill() callback for list"

    .line 105
    invoke-direct {p0, p1}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;)V

    .line 108
    throw p0

    .line 109
    :cond_4
    new-instance p0, Lkotlin/NotImplementedError;

    .line 111
    const-string p1, "An operation is not implemented: b/138604541: Add onFill() callback for date"

    .line 113
    invoke-direct {p0, p1}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;)V

    .line 116
    throw p0

    .line 117
    :cond_5
    :goto_2
    return-void
.end method

.method public static final b(Landroidx/compose/ui/autofill/b;Landroid/view/ViewStructure;)V
    .locals 12
    .param p0    # Landroidx/compose/ui/autofill/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->d()Landroidx/compose/ui/autofill/u;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/u;->a()Ljava/util/Map;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto/16 :goto_3

    .line 17
    :cond_0
    sget-object v0, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->d()Landroidx/compose/ui/autofill/u;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Landroidx/compose/ui/autofill/u;->a()Ljava/util/Map;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-virtual {p1, v1}, Landroid/view/ViewStructure;->addChildCount(I)I

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->d()Landroidx/compose/ui/autofill/u;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Landroidx/compose/ui/autofill/u;->a()Ljava/util/Map;

    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object v1

    .line 54
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 60
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Ljava/util/Map$Entry;

    .line 66
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Ljava/lang/Number;

    .line 72
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 75
    move-result v3

    .line 76
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroidx/compose/ui/autofill/s;

    .line 82
    sget-object v4, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 84
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    invoke-virtual {p1, v0}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->e()Landroid/view/autofill/AutofillId;

    .line 94
    move-result-object v6

    .line 95
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-virtual {v5, v6, v3}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    .line 101
    invoke-virtual {p0}, Landroidx/compose/ui/autofill/b;->f()Landroid/view/View;

    .line 104
    move-result-object v6

    .line 105
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    const/4 v7, 0x0

    .line 117
    invoke-virtual {v5, v3, v6, v7, v7}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    sget-object v3, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 122
    invoke-virtual {v3}, Landroidx/compose/ui/autofill/x$a;->d()Landroidx/compose/ui/autofill/x;

    .line 125
    move-result-object v3

    .line 126
    invoke-static {v3}, Landroidx/compose/ui/autofill/y;->b(Landroidx/compose/ui/autofill/x;)I

    .line 129
    move-result v3

    .line 130
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    invoke-virtual {v5, v3}, Landroid/view/ViewStructure;->setAutofillType(I)V

    .line 136
    invoke-virtual {v2}, Landroidx/compose/ui/autofill/s;->a()Ljava/util/List;

    .line 139
    move-result-object v3

    .line 140
    new-instance v6, Ljava/util/ArrayList;

    .line 142
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 145
    move-result v7

    .line 146
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 149
    move-object v7, v3

    .line 150
    check-cast v7, Ljava/util/Collection;

    .line 152
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 155
    move-result v7

    .line 156
    const/4 v8, 0x0

    .line 157
    move v9, v8

    .line 158
    :goto_1
    if-ge v9, v7, :cond_1

    .line 160
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    move-result-object v10

    .line 164
    check-cast v10, Landroidx/compose/ui/autofill/v;

    .line 166
    invoke-static {v10}, Landroidx/compose/ui/autofill/e;->b(Landroidx/compose/ui/autofill/v;)Ljava/lang/String;

    .line 169
    move-result-object v10

    .line 170
    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 173
    add-int/lit8 v9, v9, 0x1

    .line 175
    goto :goto_1

    .line 176
    :cond_1
    new-array v3, v8, [Ljava/lang/String;

    .line 178
    invoke-interface {v6, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 181
    move-result-object v3

    .line 182
    check-cast v3, [Ljava/lang/String;

    .line 184
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    invoke-virtual {v5, v3}, Landroid/view/ViewStructure;->setAutofillHints([Ljava/lang/String;)V

    .line 190
    invoke-virtual {v2}, Landroidx/compose/ui/autofill/s;->b()Lo0/j;

    .line 193
    move-result-object v2

    .line 194
    if-nez v2, :cond_2

    .line 196
    goto :goto_2

    .line 197
    :cond_2
    invoke-virtual {v2}, Lo0/j;->t()F

    .line 200
    move-result v3

    .line 201
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 204
    move-result v6

    .line 205
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 208
    move-result v3

    .line 209
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 212
    move-result v7

    .line 213
    invoke-virtual {v2}, Lo0/j;->x()F

    .line 216
    move-result v3

    .line 217
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 220
    move-result v3

    .line 221
    invoke-virtual {v2}, Lo0/j;->j()F

    .line 224
    move-result v2

    .line 225
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 228
    move-result v2

    .line 229
    sub-int v10, v3, v6

    .line 231
    sub-int v11, v2, v7

    .line 233
    sget-object v2, Landroidx/compose/ui/autofill/k;->a:Landroidx/compose/ui/autofill/k;

    .line 235
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    const/4 v8, 0x0

    .line 239
    const/4 v9, 0x0

    .line 240
    invoke-virtual/range {v5 .. v11}, Landroid/view/ViewStructure;->setDimens(IIIIII)V

    .line 243
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 245
    goto/16 :goto_0

    .line 247
    :cond_3
    :goto_3
    return-void
.end method

.class public final Landroidx/navigation/fragment/c$c;
.super Ljava/lang/Object;
.source "DialogFragmentNavigator.kt"

# interfaces
.implements Landroidx/lifecycle/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/fragment/c;-><init>(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/fragment/c$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1755#2,3:320\n528#2,7:323\n388#2,7:331\n528#2,7:338\n1#3:330\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n*L\n55#1:320,3\n70#1:323,7\n79#1:331,7\n95#1:338,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/navigation/fragment/c$c",
        "Landroidx/lifecycle/j0;",
        "Landroidx/lifecycle/o0;",
        "source",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "k",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V",
        "navigation-fragment_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDialogFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,319:1\n1755#2,3:320\n528#2,7:323\n388#2,7:331\n528#2,7:338\n1#3:330\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigator.kt\nandroidx/navigation/fragment/DialogFragmentNavigator$observer$1\n*L\n55#1:320,3\n70#1:323,7\n79#1:331,7\n95#1:338,7\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigation/fragment/c;


# direct methods
.method constructor <init>(Landroidx/navigation/fragment/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 4

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "event"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/navigation/fragment/c$c$a;->a:[I

    .line 13
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result p2

    .line 17
    aget p2, v0, p2

    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p2, v0, :cond_b

    .line 22
    const/4 v0, 0x2

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eq p2, v0, :cond_8

    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p2, v0, :cond_4

    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p2, v0, :cond_0

    .line 32
    goto/16 :goto_3

    .line 34
    :cond_0
    check-cast p1, Landroidx/fragment/app/o;

    .line 36
    iget-object p2, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 38
    invoke-static {p2}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Landroidx/navigation/y3;->d()Lkotlinx/coroutines/flow/x0;

    .line 45
    move-result-object p2

    .line 46
    invoke-interface {p2}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    check-cast p2, Ljava/lang/Iterable;

    .line 52
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    move-result-object p2

    .line 56
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 62
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    move-result-object v0

    .line 66
    move-object v2, v0

    .line 67
    check-cast v2, Landroidx/navigation/p0;

    .line 69
    invoke-virtual {v2}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 76
    move-result-object v3

    .line 77
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_1

    .line 83
    move-object v1, v0

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    check-cast v1, Landroidx/navigation/p0;

    .line 87
    if-eqz v1, :cond_3

    .line 89
    iget-object p2, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 91
    invoke-static {p2}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p2, v1}, Landroidx/navigation/y3;->f(Landroidx/navigation/p0;)V

    .line 98
    :cond_3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/d0;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1, p0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 105
    return-void

    .line 106
    :cond_4
    check-cast p1, Landroidx/fragment/app/o;

    .line 108
    invoke-virtual {p1}, Landroidx/fragment/app/o;->requireDialog()Landroid/app/Dialog;

    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 115
    move-result p2

    .line 116
    if-nez p2, :cond_e

    .line 118
    iget-object p2, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 120
    invoke-static {p2}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 123
    move-result-object p2

    .line 124
    invoke-virtual {p2}, Landroidx/navigation/y3;->c()Lkotlinx/coroutines/flow/x0;

    .line 127
    move-result-object p2

    .line 128
    invoke-interface {p2}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 131
    move-result-object p2

    .line 132
    check-cast p2, Ljava/util/List;

    .line 134
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 137
    move-result v0

    .line 138
    invoke-interface {p2, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 141
    move-result-object v0

    .line 142
    :cond_5
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_6

    .line 148
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Landroidx/navigation/p0;

    .line 154
    invoke-virtual {v1}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 161
    move-result-object v2

    .line 162
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_5

    .line 168
    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    .line 171
    move-result v0

    .line 172
    goto :goto_1

    .line 173
    :cond_6
    const/4 v0, -0x1

    .line 174
    :goto_1
    invoke-static {p2, v0}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Landroidx/navigation/p0;

    .line 180
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 183
    move-result-object p2

    .line 184
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    move-result p2

    .line 188
    if-nez p2, :cond_7

    .line 190
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 193
    :cond_7
    if-eqz v1, :cond_e

    .line 195
    iget-object p1, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 197
    const/4 p2, 0x0

    .line 198
    invoke-static {p1, v0, v1, p2}, Landroidx/navigation/fragment/c;->s(Landroidx/navigation/fragment/c;ILandroidx/navigation/p0;Z)V

    .line 201
    return-void

    .line 202
    :cond_8
    check-cast p1, Landroidx/fragment/app/o;

    .line 204
    iget-object p2, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 206
    invoke-static {p2}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 209
    move-result-object p2

    .line 210
    invoke-virtual {p2}, Landroidx/navigation/y3;->d()Lkotlinx/coroutines/flow/x0;

    .line 213
    move-result-object p2

    .line 214
    invoke-interface {p2}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 217
    move-result-object p2

    .line 218
    check-cast p2, Ljava/lang/Iterable;

    .line 220
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 223
    move-result-object p2

    .line 224
    :cond_9
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_a

    .line 230
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 233
    move-result-object v0

    .line 234
    move-object v2, v0

    .line 235
    check-cast v2, Landroidx/navigation/p0;

    .line 237
    invoke-virtual {v2}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 244
    move-result-object v3

    .line 245
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 248
    move-result v2

    .line 249
    if-eqz v2, :cond_9

    .line 251
    move-object v1, v0

    .line 252
    goto :goto_2

    .line 253
    :cond_a
    check-cast v1, Landroidx/navigation/p0;

    .line 255
    if-eqz v1, :cond_e

    .line 257
    iget-object p1, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 259
    invoke-static {p1}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {p1, v1}, Landroidx/navigation/y3;->f(Landroidx/navigation/p0;)V

    .line 266
    return-void

    .line 267
    :cond_b
    check-cast p1, Landroidx/fragment/app/o;

    .line 269
    iget-object p2, p0, Landroidx/navigation/fragment/c$c;->a:Landroidx/navigation/fragment/c;

    .line 271
    invoke-static {p2}, Landroidx/navigation/fragment/c;->r(Landroidx/navigation/fragment/c;)Landroidx/navigation/y3;

    .line 274
    move-result-object p2

    .line 275
    invoke-virtual {p2}, Landroidx/navigation/y3;->c()Lkotlinx/coroutines/flow/x0;

    .line 278
    move-result-object p2

    .line 279
    invoke-interface {p2}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 282
    move-result-object p2

    .line 283
    check-cast p2, Ljava/lang/Iterable;

    .line 285
    instance-of v0, p2, Ljava/util/Collection;

    .line 287
    if-eqz v0, :cond_c

    .line 289
    move-object v0, p2

    .line 290
    check-cast v0, Ljava/util/Collection;

    .line 292
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_c

    .line 298
    goto :goto_4

    .line 299
    :cond_c
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 302
    move-result-object p2

    .line 303
    :cond_d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_f

    .line 309
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 312
    move-result-object v0

    .line 313
    check-cast v0, Landroidx/navigation/p0;

    .line 315
    invoke-virtual {v0}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 318
    move-result-object v0

    .line 319
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 322
    move-result-object v1

    .line 323
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_d

    .line 329
    :cond_e
    :goto_3
    return-void

    .line 330
    :cond_f
    :goto_4
    invoke-virtual {p1}, Landroidx/fragment/app/o;->dismiss()V

    .line 333
    return-void
.end method

.class public final Landroidx/navigationevent/compose/g0;
.super Ljava/lang/Object;
.source "RememberNavigationEventDispatcherOwner.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRememberNavigationEventDispatcherOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,94:1\n1282#2,6:95\n1282#2,6:101\n1282#2,6:107\n1282#2,6:113\n66#3,5:119\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n*L\n68#1:95,6\n77#1:101,6\n80#1:107,6\n82#1:113,6\n80#1:119,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a%\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "",
        "enabled",
        "Landroidx/navigationevent/d;",
        "parent",
        "b",
        "(ZLandroidx/navigationevent/d;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/d;",
        "navigationevent-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRememberNavigationEventDispatcherOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,94:1\n1282#2,6:95\n1282#2,6:101\n1282#2,6:107\n1282#2,6:113\n66#3,5:119\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n*L\n68#1:95,6\n77#1:101,6\n80#1:107,6\n82#1:113,6\n80#1:119,5\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroidx/navigationevent/c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/navigationevent/compose/g0$b;

    .line 3
    invoke-direct {p1, p0}, Landroidx/navigationevent/compose/g0$b;-><init>(Landroidx/navigationevent/c;)V

    .line 6
    return-object p1
.end method

.method public static final b(ZLandroidx/navigationevent/d;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/d;
    .locals 7
    .param p1    # Landroidx/navigationevent/d;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    const/4 v0, 0x6

    .line 10
    if-eqz p4, :cond_2

    .line 12
    sget-object p1, Landroidx/navigationevent/compose/i;->a:Landroidx/navigationevent/compose/i;

    .line 14
    invoke-virtual {p1, p2, v0}, Landroidx/navigationevent/compose/i;->c(Landroidx/compose/runtime/h0;I)Landroidx/navigationevent/d;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    const-string p1, "No NavigationEventDispatcherOwner provided in LocalNavigationEventDispatcherOwner. If you intended to create a root dispatcher, explicitly pass null as the parent."

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p0

    .line 29
    :cond_2
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 32
    move-result p4

    .line 33
    if-eqz p4, :cond_3

    .line 35
    const-string p4, "androidx.navigationevent.compose.rememberNavigationEventDispatcherOwner (RememberNavigationEventDispatcherOwner.kt:65)"

    .line 37
    const v2, -0x1410aab5

    .line 40
    const/4 v3, -0x1

    .line 41
    invoke-static {v2, p3, v3, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 44
    :cond_3
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result p4

    .line 48
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    if-nez p4, :cond_4

    .line 54
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 56
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 59
    move-result-object p4

    .line 60
    if-ne v2, p4, :cond_6

    .line 62
    :cond_4
    if-eqz p1, :cond_5

    .line 64
    new-instance p4, Landroidx/navigationevent/c;

    .line 66
    invoke-interface {p1}, Landroidx/navigationevent/d;->getNavigationEventDispatcher()Landroidx/navigationevent/c;

    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p4, p1}, Landroidx/navigationevent/c;-><init>(Landroidx/navigationevent/c;)V

    .line 73
    move-object v2, p4

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    new-instance p1, Landroidx/navigationevent/c;

    .line 77
    invoke-direct {p1}, Landroidx/navigationevent/c;-><init>()V

    .line 80
    move-object v2, p1

    .line 81
    :goto_1
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 84
    :cond_6
    check-cast v2, Landroidx/navigationevent/c;

    .line 86
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 93
    move-result p4

    .line 94
    and-int/lit8 v3, p3, 0xe

    .line 96
    xor-int/lit8 v4, v3, 0x6

    .line 98
    const/4 v5, 0x0

    .line 99
    const/4 v6, 0x4

    .line 100
    if-le v4, v6, :cond_7

    .line 102
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_9

    .line 108
    :cond_7
    and-int/2addr p3, v0

    .line 109
    if-ne p3, v6, :cond_8

    .line 111
    goto :goto_2

    .line 112
    :cond_8
    move v1, v5

    .line 113
    :cond_9
    :goto_2
    or-int p3, p4, v1

    .line 115
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 118
    move-result-object p4

    .line 119
    if-nez p3, :cond_a

    .line 121
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 123
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 126
    move-result-object p3

    .line 127
    if-ne p4, p3, :cond_b

    .line 129
    :cond_a
    new-instance p4, Landroidx/navigationevent/compose/g0$a;

    .line 131
    const/4 p3, 0x0

    .line 132
    invoke-direct {p4, v2, p0, p3}, Landroidx/navigationevent/compose/g0$a;-><init>(Landroidx/navigationevent/c;ZLkotlin/coroutines/Continuation;)V

    .line 135
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 138
    :cond_b
    check-cast p4, Lkotlin/jvm/functions/Function2;

    .line 140
    invoke-static {p1, p4, p2, v3}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 143
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 146
    move-result p0

    .line 147
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 150
    move-result-object p1

    .line 151
    if-nez p0, :cond_c

    .line 153
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 155
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 158
    move-result-object p0

    .line 159
    if-ne p1, p0, :cond_d

    .line 161
    :cond_c
    new-instance p1, Landroidx/navigationevent/compose/f0;

    .line 163
    invoke-direct {p1, v2}, Landroidx/navigationevent/compose/f0;-><init>(Landroidx/navigationevent/c;)V

    .line 166
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 169
    :cond_d
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 171
    invoke-static {v2, p1, p2, v5}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 174
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 177
    move-result p0

    .line 178
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 181
    move-result-object p1

    .line 182
    if-nez p0, :cond_e

    .line 184
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 186
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 189
    move-result-object p0

    .line 190
    if-ne p1, p0, :cond_f

    .line 192
    :cond_e
    new-instance p1, Landroidx/navigationevent/compose/a;

    .line 194
    invoke-direct {p1, v2}, Landroidx/navigationevent/compose/a;-><init>(Landroidx/navigationevent/c;)V

    .line 197
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 200
    :cond_f
    check-cast p1, Landroidx/navigationevent/compose/a;

    .line 202
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 205
    move-result p0

    .line 206
    if-eqz p0, :cond_10

    .line 208
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 211
    :cond_10
    return-object p1
.end method

.method private static final c(Landroidx/navigationevent/c;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/navigationevent/compose/g0$b;

    .line 3
    invoke-direct {p1, p0}, Landroidx/navigationevent/compose/g0$b;-><init>(Landroidx/navigationevent/c;)V

    .line 6
    return-object p1
.end method

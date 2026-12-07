.class public final Landroidx/compose/ui/focus/h0;
.super Ljava/lang/Object;
.source "FocusPropertiesModifierNode.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusPropertiesModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,44:1\n119#2:45\n321#3,5:46\n159#3:51\n160#3:56\n161#3,3:60\n164#3:64\n165#3,9:66\n573#3:75\n586#3,12:76\n602#3,2:89\n604#3,17:94\n621#3,8:114\n174#3,6:122\n57#4,4:52\n1107#5:57\n1085#5,2:58\n519#6:63\n44#6:65\n247#7:88\n240#8,3:91\n243#8,3:111\n*S KotlinDebug\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n*L\n38#1:45\n38#1:46,5\n38#1:51\n38#1:56\n38#1:60,3\n38#1:64\n38#1:66,9\n38#1:75\n38#1:76,12\n38#1:89,2\n38#1:94,17\n38#1:114,8\n38#1:122,6\n38#1:52,4\n38#1:57\n38#1:58,2\n38#1:63\n38#1:65\n38#1:88\n38#1:91,3\n38#1:111,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/focus/g0;",
        "",
        "a",
        "(Landroidx/compose/ui/focus/g0;)V",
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
        "SMAP\nFocusPropertiesModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,44:1\n119#2:45\n321#3,5:46\n159#3:51\n160#3:56\n161#3,3:60\n164#3:64\n165#3,9:66\n573#3:75\n586#3,12:76\n602#3,2:89\n604#3,17:94\n621#3,8:114\n174#3,6:122\n57#4,4:52\n1107#5:57\n1085#5,2:58\n519#6:63\n44#6:65\n247#7:88\n240#8,3:91\n243#8,3:111\n*S KotlinDebug\n*F\n+ 1 FocusPropertiesModifierNode.kt\nandroidx/compose/ui/focus/FocusPropertiesModifierNodeKt\n*L\n38#1:45\n38#1:46,5\n38#1:51\n38#1:56\n38#1:60,3\n38#1:64\n38#1:66,9\n38#1:75\n38#1:76,12\n38#1:89,2\n38#1:94,17\n38#1:114,8\n38#1:122,6\n38#1:52,4\n38#1:57\n38#1:58,2\n38#1:63\n38#1:65\n38#1:88\n38#1:91,3\n38#1:111,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/focus/g0;)V
    .locals 9
    .param p0    # Landroidx/compose/ui/focus/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "visitChildren called on an unattached node"

    .line 13
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 16
    :cond_0
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 18
    const/16 v1, 0x10

    .line 20
    new-array v2, v1, [Landroidx/compose/ui/g0$d;

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v0, v2, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 26
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 33
    move-result-object v2

    .line 34
    if-nez v2, :cond_1

    .line 36
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {v0, p0, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 47
    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_c

    .line 53
    const/4 p0, 0x1

    .line 54
    invoke-static {v0, p0}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Landroidx/compose/ui/g0$d;

    .line 60
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->yb()I

    .line 63
    move-result v4

    .line 64
    and-int/lit16 v4, v4, 0x400

    .line 66
    if-nez v4, :cond_3

    .line 68
    invoke-static {v0, v2, v3}, Landroidx/compose/ui/node/k;->a(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    :goto_1
    if-eqz v2, :cond_2

    .line 74
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 77
    move-result v4

    .line 78
    and-int/lit16 v4, v4, 0x400

    .line 80
    if-eqz v4, :cond_b

    .line 82
    const/4 v4, 0x0

    .line 83
    move-object v5, v4

    .line 84
    :goto_2
    if-eqz v2, :cond_2

    .line 86
    instance-of v6, v2, Landroidx/compose/ui/focus/z0;

    .line 88
    if-eqz v6, :cond_4

    .line 90
    check-cast v2, Landroidx/compose/ui/focus/z0;

    .line 92
    invoke-static {v2}, Landroidx/compose/ui/focus/a1;->a(Landroidx/compose/ui/focus/z0;)V

    .line 95
    goto :goto_5

    .line 96
    :cond_4
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 99
    move-result v6

    .line 100
    and-int/lit16 v6, v6, 0x400

    .line 102
    if-eqz v6, :cond_a

    .line 104
    instance-of v6, v2, Landroidx/compose/ui/node/m;

    .line 106
    if-eqz v6, :cond_a

    .line 108
    move-object v6, v2

    .line 109
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 111
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 114
    move-result-object v6

    .line 115
    move v7, v3

    .line 116
    :goto_3
    if-eqz v6, :cond_9

    .line 118
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 121
    move-result v8

    .line 122
    and-int/lit16 v8, v8, 0x400

    .line 124
    if-eqz v8, :cond_8

    .line 126
    add-int/lit8 v7, v7, 0x1

    .line 128
    if-ne v7, p0, :cond_5

    .line 130
    move-object v2, v6

    .line 131
    goto :goto_4

    .line 132
    :cond_5
    if-nez v5, :cond_6

    .line 134
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 136
    new-array v8, v1, [Landroidx/compose/ui/g0$d;

    .line 138
    invoke-direct {v5, v8, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 141
    :cond_6
    if-eqz v2, :cond_7

    .line 143
    invoke-virtual {v5, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 146
    move-object v2, v4

    .line 147
    :cond_7
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 150
    :cond_8
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 153
    move-result-object v6

    .line 154
    goto :goto_3

    .line 155
    :cond_9
    if-ne v7, p0, :cond_a

    .line 157
    goto :goto_2

    .line 158
    :cond_a
    :goto_5
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 161
    move-result-object v2

    .line 162
    goto :goto_2

    .line 163
    :cond_b
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 166
    move-result-object v2

    .line 167
    goto :goto_1

    .line 168
    :cond_c
    return-void
.end method

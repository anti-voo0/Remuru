.class public final Landroidx/savedstate/serialization/o;
.super Ljava/lang/Object;
.source "SavedStateEncoder.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a/\u0010\u0006\u001a\u00020\u0005\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "T",
        "Landroidx/savedstate/serialization/m;",
        "Lkotlinx/serialization/b0;",
        "strategy",
        "value",
        "",
        "a",
        "(Landroidx/savedstate/serialization/m;Lkotlinx/serialization/b0;Ljava/lang/Object;)Z",
        "savedstate_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/savedstate/serialization/m;Lkotlinx/serialization/b0;Ljava/lang/Object;)Z
    .locals 1
    .param p0    # Landroidx/savedstate/serialization/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlinx/serialization/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/savedstate/serialization/m;",
            "Lkotlinx/serialization/b0<",
            "-TT;>;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "strategy"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p1}, Lkotlinx/serialization/b0;->a()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Landroidx/savedstate/serialization/e;->j()Lkotlinx/serialization/descriptors/f;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    sget-object p1, Landroidx/savedstate/serialization/serializers/d;->a:Landroidx/savedstate/serialization/serializers/d;

    .line 27
    const-string v0, "null cannot be cast to non-null type kotlin.CharSequence"

    .line 29
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    check-cast p2, Ljava/lang/CharSequence;

    .line 34
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/d;->g(Lkotlinx/serialization/encoding/h;Ljava/lang/CharSequence;)V

    .line 37
    goto/16 :goto_5

    .line 39
    :cond_0
    invoke-static {}, Landroidx/savedstate/serialization/e;->p()Lkotlinx/serialization/descriptors/f;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    sget-object p1, Landroidx/savedstate/serialization/serializers/f;->b:Landroidx/savedstate/serialization/serializers/f;

    .line 51
    const-string v0, "null cannot be cast to non-null type android.os.Parcelable"

    .line 53
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    check-cast p2, Landroid/os/Parcelable;

    .line 58
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/m;->g(Lkotlinx/serialization/encoding/h;Landroid/os/Parcelable;)V

    .line 61
    goto/16 :goto_5

    .line 63
    :cond_1
    invoke-static {}, Landroidx/savedstate/serialization/e;->m()Lkotlinx/serialization/descriptors/f;

    .line 66
    move-result-object v0

    .line 67
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 73
    sget-object p1, Landroidx/savedstate/serialization/serializers/e;->b:Landroidx/savedstate/serialization/serializers/e;

    .line 75
    const-string v0, "null cannot be cast to non-null type java.io.Serializable"

    .line 77
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    check-cast p2, Ljava/io/Serializable;

    .line 82
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/h;->g(Lkotlinx/serialization/encoding/h;Ljava/io/Serializable;)V

    .line 85
    goto/16 :goto_5

    .line 87
    :cond_2
    invoke-static {}, Landroidx/savedstate/serialization/e;->l()Lkotlinx/serialization/descriptors/f;

    .line 90
    move-result-object v0

    .line 91
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_3

    .line 97
    sget-object p1, Landroidx/savedstate/serialization/serializers/g;->a:Landroidx/savedstate/serialization/serializers/g;

    .line 99
    const-string v0, "null cannot be cast to non-null type android.os.IBinder"

    .line 101
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    check-cast p2, Landroid/os/IBinder;

    .line 106
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/g;->g(Lkotlinx/serialization/encoding/h;Landroid/os/IBinder;)V

    .line 109
    goto/16 :goto_5

    .line 111
    :cond_3
    invoke-static {}, Landroidx/savedstate/serialization/e;->a()Lkotlinx/serialization/descriptors/f;

    .line 114
    move-result-object v0

    .line 115
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_d

    .line 121
    invoke-static {}, Landroidx/savedstate/serialization/e;->h()Lkotlinx/serialization/descriptors/f;

    .line 124
    move-result-object v0

    .line 125
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_4

    .line 131
    goto/16 :goto_4

    .line 133
    :cond_4
    invoke-static {}, Landroidx/savedstate/serialization/e;->c()Lkotlinx/serialization/descriptors/f;

    .line 136
    move-result-object v0

    .line 137
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_c

    .line 143
    invoke-static {}, Landroidx/savedstate/serialization/e;->k()Lkotlinx/serialization/descriptors/f;

    .line 146
    move-result-object v0

    .line 147
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_5

    .line 153
    goto/16 :goto_3

    .line 155
    :cond_5
    invoke-static {}, Landroidx/savedstate/serialization/e;->e()Lkotlinx/serialization/descriptors/f;

    .line 158
    move-result-object v0

    .line 159
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_b

    .line 165
    invoke-static {}, Landroidx/savedstate/serialization/e;->n()Lkotlinx/serialization/descriptors/f;

    .line 168
    move-result-object v0

    .line 169
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_6

    .line 175
    goto :goto_2

    .line 176
    :cond_6
    invoke-static {}, Landroidx/savedstate/serialization/e;->g()Lkotlinx/serialization/descriptors/f;

    .line 179
    move-result-object v0

    .line 180
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_a

    .line 186
    invoke-static {}, Landroidx/savedstate/serialization/e;->q()Lkotlinx/serialization/descriptors/f;

    .line 189
    move-result-object v0

    .line 190
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_7

    .line 196
    goto :goto_1

    .line 197
    :cond_7
    invoke-static {}, Landroidx/savedstate/serialization/e;->s()Lkotlinx/serialization/descriptors/f;

    .line 200
    move-result-object v0

    .line 201
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_9

    .line 207
    invoke-static {}, Landroidx/savedstate/serialization/e;->r()Lkotlinx/serialization/descriptors/f;

    .line 210
    move-result-object v0

    .line 211
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_9

    .line 217
    invoke-static {}, Landroidx/savedstate/serialization/e;->d()Lkotlinx/serialization/descriptors/f;

    .line 220
    move-result-object v0

    .line 221
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    move-result p1

    .line 225
    if-eqz p1, :cond_8

    .line 227
    goto :goto_0

    .line 228
    :cond_8
    const/4 p0, 0x0

    .line 229
    return p0

    .line 230
    :cond_9
    :goto_0
    sget-object p1, Landroidx/savedstate/serialization/serializers/s;->a:Landroidx/savedstate/serialization/serializers/s;

    .line 232
    const-string v0, "null cannot be cast to non-null type android.util.SparseArray<android.os.Parcelable>"

    .line 234
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    check-cast p2, Landroid/util/SparseArray;

    .line 239
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/s;->g(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V

    .line 242
    goto :goto_5

    .line 243
    :cond_a
    :goto_1
    sget-object p1, Landroidx/savedstate/serialization/serializers/l;->a:Landroidx/savedstate/serialization/serializers/l;

    .line 245
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<android.os.Parcelable>"

    .line 247
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    check-cast p2, Ljava/util/List;

    .line 252
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/l;->g(Lkotlinx/serialization/encoding/h;Ljava/util/List;)V

    .line 255
    goto :goto_5

    .line 256
    :cond_b
    :goto_2
    sget-object p1, Landroidx/savedstate/serialization/serializers/k;->a:Landroidx/savedstate/serialization/serializers/k;

    .line 258
    const-string v0, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>"

    .line 260
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    check-cast p2, [Landroid/os/Parcelable;

    .line 265
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/k;->g(Lkotlinx/serialization/encoding/h;[Landroid/os/Parcelable;)V

    .line 268
    goto :goto_5

    .line 269
    :cond_c
    :goto_3
    sget-object p1, Landroidx/savedstate/serialization/serializers/c;->a:Landroidx/savedstate/serialization/serializers/c;

    .line 271
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.CharSequence>"

    .line 273
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 276
    check-cast p2, Ljava/util/List;

    .line 278
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/c;->g(Lkotlinx/serialization/encoding/h;Ljava/util/List;)V

    .line 281
    goto :goto_5

    .line 282
    :cond_d
    :goto_4
    sget-object p1, Landroidx/savedstate/serialization/serializers/b;->a:Landroidx/savedstate/serialization/serializers/b;

    .line 284
    const-string v0, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>"

    .line 286
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    check-cast p2, [Ljava/lang/CharSequence;

    .line 291
    invoke-virtual {p1, p0, p2}, Landroidx/savedstate/serialization/serializers/b;->g(Lkotlinx/serialization/encoding/h;[Ljava/lang/CharSequence;)V

    .line 294
    :goto_5
    const/4 p0, 0x1

    .line 295
    return p0
.end method

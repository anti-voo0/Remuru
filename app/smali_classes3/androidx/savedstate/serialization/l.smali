.class public final Landroidx/savedstate/serialization/l;
.super Ljava/lang/Object;
.source "SavedStateDecoder.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a+\u0010\n\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\t0\u00080\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "T",
        "Landroidx/savedstate/serialization/j;",
        "Lkotlinx/serialization/e;",
        "strategy",
        "a",
        "(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/e;)Ljava/lang/Object;",
        "referenceArraySerializer",
        "Lkotlin/reflect/KClass;",
        "",
        "",
        "b",
        "(Lkotlinx/serialization/e;)Lkotlin/reflect/KClass;",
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
.method public static final a(Landroidx/savedstate/serialization/j;Lkotlinx/serialization/e;)Ljava/lang/Object;
    .locals 2
    .param p0    # Landroidx/savedstate/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/savedstate/serialization/j;",
            "Lkotlinx/serialization/e<",
            "+TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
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
    invoke-interface {p1}, Lkotlinx/serialization/e;->a()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Landroidx/savedstate/serialization/e;->j()Lkotlinx/serialization/descriptors/f;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    sget-object p1, Landroidx/savedstate/serialization/serializers/d;->a:Landroidx/savedstate/serialization/serializers/d;

    .line 27
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/d;->f(Lkotlinx/serialization/encoding/f;)Ljava/lang/CharSequence;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    invoke-static {}, Landroidx/savedstate/serialization/e;->p()Lkotlinx/serialization/descriptors/f;

    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 42
    sget-object p1, Landroidx/savedstate/serialization/serializers/f;->b:Landroidx/savedstate/serialization/serializers/f;

    .line 44
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/m;->f(Lkotlinx/serialization/encoding/f;)Landroid/os/Parcelable;

    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    invoke-static {}, Landroidx/savedstate/serialization/e;->m()Lkotlinx/serialization/descriptors/f;

    .line 52
    move-result-object v1

    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 59
    sget-object p1, Landroidx/savedstate/serialization/serializers/e;->b:Landroidx/savedstate/serialization/serializers/e;

    .line 61
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/h;->f(Lkotlinx/serialization/encoding/f;)Ljava/io/Serializable;

    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_2
    invoke-static {}, Landroidx/savedstate/serialization/e;->l()Lkotlinx/serialization/descriptors/f;

    .line 69
    move-result-object v1

    .line 70
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_3

    .line 76
    sget-object p1, Landroidx/savedstate/serialization/serializers/g;->a:Landroidx/savedstate/serialization/serializers/g;

    .line 78
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/g;->f(Lkotlinx/serialization/encoding/f;)Landroid/os/IBinder;

    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_3
    invoke-static {}, Landroidx/savedstate/serialization/e;->a()Lkotlinx/serialization/descriptors/f;

    .line 86
    move-result-object v1

    .line 87
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_d

    .line 93
    invoke-static {}, Landroidx/savedstate/serialization/e;->h()Lkotlinx/serialization/descriptors/f;

    .line 96
    move-result-object v1

    .line 97
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_4

    .line 103
    goto/16 :goto_3

    .line 105
    :cond_4
    invoke-static {}, Landroidx/savedstate/serialization/e;->c()Lkotlinx/serialization/descriptors/f;

    .line 108
    move-result-object v1

    .line 109
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_c

    .line 115
    invoke-static {}, Landroidx/savedstate/serialization/e;->k()Lkotlinx/serialization/descriptors/f;

    .line 118
    move-result-object v1

    .line 119
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_5

    .line 125
    goto/16 :goto_2

    .line 127
    :cond_5
    invoke-static {}, Landroidx/savedstate/serialization/e;->e()Lkotlinx/serialization/descriptors/f;

    .line 130
    move-result-object v1

    .line 131
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_6

    .line 137
    sget-object v0, Landroidx/savedstate/serialization/serializers/k;->a:Landroidx/savedstate/serialization/serializers/k;

    .line 139
    invoke-virtual {v0, p0}, Landroidx/savedstate/serialization/serializers/k;->f(Lkotlinx/serialization/encoding/f;)[Landroid/os/Parcelable;

    .line 142
    move-result-object p0

    .line 143
    invoke-static {p1}, Landroidx/savedstate/serialization/l;->b(Lkotlinx/serialization/e;)Lkotlin/reflect/KClass;

    .line 146
    move-result-object p1

    .line 147
    array-length v0, p0

    .line 148
    invoke-static {p1}, Lkotlin/jvm/JvmClassMappingKt;->e(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 151
    move-result-object p1

    .line 152
    invoke-static {p0, v0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :cond_6
    invoke-static {}, Landroidx/savedstate/serialization/e;->n()Lkotlinx/serialization/descriptors/f;

    .line 160
    move-result-object p1

    .line 161
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    move-result p1

    .line 165
    if-eqz p1, :cond_7

    .line 167
    sget-object p1, Landroidx/savedstate/serialization/serializers/k;->a:Landroidx/savedstate/serialization/serializers/k;

    .line 169
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/k;->f(Lkotlinx/serialization/encoding/f;)[Landroid/os/Parcelable;

    .line 172
    move-result-object p0

    .line 173
    return-object p0

    .line 174
    :cond_7
    invoke-static {}, Landroidx/savedstate/serialization/e;->g()Lkotlinx/serialization/descriptors/f;

    .line 177
    move-result-object p1

    .line 178
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_b

    .line 184
    invoke-static {}, Landroidx/savedstate/serialization/e;->q()Lkotlinx/serialization/descriptors/f;

    .line 187
    move-result-object p1

    .line 188
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_8

    .line 194
    goto :goto_1

    .line 195
    :cond_8
    invoke-static {}, Landroidx/savedstate/serialization/e;->s()Lkotlinx/serialization/descriptors/f;

    .line 198
    move-result-object p1

    .line 199
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    move-result p1

    .line 203
    if-nez p1, :cond_a

    .line 205
    invoke-static {}, Landroidx/savedstate/serialization/e;->r()Lkotlinx/serialization/descriptors/f;

    .line 208
    move-result-object p1

    .line 209
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    move-result p1

    .line 213
    if-nez p1, :cond_a

    .line 215
    invoke-static {}, Landroidx/savedstate/serialization/e;->d()Lkotlinx/serialization/descriptors/f;

    .line 218
    move-result-object p1

    .line 219
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    move-result p1

    .line 223
    if-eqz p1, :cond_9

    .line 225
    goto :goto_0

    .line 226
    :cond_9
    const/4 p0, 0x0

    .line 227
    return-object p0

    .line 228
    :cond_a
    :goto_0
    sget-object p1, Landroidx/savedstate/serialization/serializers/s;->a:Landroidx/savedstate/serialization/serializers/s;

    .line 230
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/s;->f(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;

    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :cond_b
    :goto_1
    sget-object p1, Landroidx/savedstate/serialization/serializers/l;->a:Landroidx/savedstate/serialization/serializers/l;

    .line 237
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/l;->f(Lkotlinx/serialization/encoding/f;)Ljava/util/List;

    .line 240
    move-result-object p0

    .line 241
    return-object p0

    .line 242
    :cond_c
    :goto_2
    sget-object p1, Landroidx/savedstate/serialization/serializers/c;->a:Landroidx/savedstate/serialization/serializers/c;

    .line 244
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/c;->f(Lkotlinx/serialization/encoding/f;)Ljava/util/List;

    .line 247
    move-result-object p0

    .line 248
    return-object p0

    .line 249
    :cond_d
    :goto_3
    sget-object p1, Landroidx/savedstate/serialization/serializers/b;->a:Landroidx/savedstate/serialization/serializers/b;

    .line 251
    invoke-virtual {p1, p0}, Landroidx/savedstate/serialization/serializers/b;->f(Lkotlinx/serialization/encoding/f;)[Ljava/lang/CharSequence;

    .line 254
    move-result-object p0

    .line 255
    return-object p0
.end method

.method private static final b(Lkotlinx/serialization/e;)Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/e<",
            "*>;)",
            "Lkotlin/reflect/KClass<",
            "[",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/savedstate/serialization/c;->d:Landroidx/savedstate/serialization/c;

    .line 3
    invoke-interface {p0, v0}, Lkotlinx/serialization/e;->d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

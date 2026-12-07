.class public final Landroidx/navigation/serialization/e;
.super Ljava/lang/Object;
.source "NavTypeConverter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/serialization/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\u0008\u00030\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lkotlinx/serialization/descriptors/f;",
        "Landroidx/navigation/g3;",
        "a",
        "(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;",
        "Landroidx/navigation/serialization/d;",
        "c",
        "(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;",
        "Lkotlin/reflect/KType;",
        "kType",
        "",
        "b",
        "(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KType;)Z",
        "navigation-common_release"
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
.method public static final a(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;
    .locals 3
    .param p0    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/descriptors/f;",
            ")",
            "Landroidx/navigation/g3<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0}, Landroidx/navigation/serialization/e;->c(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Landroidx/navigation/serialization/e$a;->a:[I

    .line 12
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    move-result v0

    .line 16
    aget v0, v1, v0

    .line 18
    const/4 v2, 0x0

    .line 19
    packed-switch v0, :pswitch_data_0

    .line 22
    sget-object p0, Landroidx/navigation/serialization/s;->t:Landroidx/navigation/serialization/s;

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    invoke-static {p0}, Landroidx/navigation/serialization/f;->d(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;

    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_1
    invoke-interface {p0, v2}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Landroidx/navigation/serialization/e;->c(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 41
    move-result v0

    .line 42
    aget v0, v1, v0

    .line 44
    packed-switch v0, :pswitch_data_1

    .line 47
    sget-object p0, Landroidx/navigation/serialization/s;->t:Landroidx/navigation/serialization/s;

    .line 49
    return-object p0

    .line 50
    :pswitch_2
    invoke-static {p0}, Landroidx/navigation/serialization/f;->c(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_3
    sget-object p0, Landroidx/navigation/g3;->j:Landroidx/navigation/g3;

    .line 57
    return-object p0

    .line 58
    :pswitch_4
    sget-object p0, Landroidx/navigation/g3;->m:Landroidx/navigation/g3;

    .line 60
    return-object p0

    .line 61
    :pswitch_5
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 63
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->c()Landroidx/navigation/g3;

    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :pswitch_6
    sget-object p0, Landroidx/navigation/g3;->p:Landroidx/navigation/g3;

    .line 70
    return-object p0

    .line 71
    :pswitch_7
    sget-object p0, Landroidx/navigation/g3;->g:Landroidx/navigation/g3;

    .line 73
    return-object p0

    .line 74
    :pswitch_8
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 76
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->k()Landroidx/navigation/g3;

    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_9
    sget-object p0, Landroidx/navigation/g3;->s:Landroidx/navigation/g3;

    .line 83
    return-object p0

    .line 84
    :pswitch_a
    invoke-interface {p0, v2}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Landroidx/navigation/serialization/e;->c(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;

    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 95
    move-result p0

    .line 96
    aget p0, v1, p0

    .line 98
    const/4 v0, 0x1

    .line 99
    if-eq p0, v0, :cond_1

    .line 101
    const/4 v0, 0x2

    .line 102
    if-eq p0, v0, :cond_0

    .line 104
    sget-object p0, Landroidx/navigation/serialization/s;->t:Landroidx/navigation/serialization/s;

    .line 106
    return-object p0

    .line 107
    :cond_0
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 109
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->j()Landroidx/navigation/g3;

    .line 112
    move-result-object p0

    .line 113
    return-object p0

    .line 114
    :cond_1
    sget-object p0, Landroidx/navigation/g3;->r:Landroidx/navigation/g3;

    .line 116
    return-object p0

    .line 117
    :pswitch_b
    sget-object p0, Landroidx/navigation/g3;->i:Landroidx/navigation/g3;

    .line 119
    return-object p0

    .line 120
    :pswitch_c
    sget-object p0, Landroidx/navigation/g3;->l:Landroidx/navigation/g3;

    .line 122
    return-object p0

    .line 123
    :pswitch_d
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 125
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->b()Landroidx/navigation/g3;

    .line 128
    move-result-object p0

    .line 129
    return-object p0

    .line 130
    :pswitch_e
    sget-object p0, Landroidx/navigation/g3;->o:Landroidx/navigation/g3;

    .line 132
    return-object p0

    .line 133
    :pswitch_f
    sget-object p0, Landroidx/navigation/g3;->f:Landroidx/navigation/g3;

    .line 135
    return-object p0

    .line 136
    :pswitch_10
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 138
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->h()Landroidx/navigation/g3;

    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :pswitch_11
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 145
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->f()Landroidx/navigation/g3;

    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :pswitch_12
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 152
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->d()Landroidx/navigation/g3;

    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :pswitch_13
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 159
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->a()Landroidx/navigation/g3;

    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :pswitch_14
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 166
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->g()Landroidx/navigation/g3;

    .line 169
    move-result-object p0

    .line 170
    return-object p0

    .line 171
    :pswitch_15
    invoke-static {p0}, Landroidx/navigation/serialization/f;->b(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;

    .line 174
    move-result-object p0

    .line 175
    return-object p0

    .line 176
    :pswitch_16
    sget-object p0, Landroidx/navigation/g3;->h:Landroidx/navigation/g3;

    .line 178
    return-object p0

    .line 179
    :pswitch_17
    sget-object p0, Landroidx/navigation/g3;->k:Landroidx/navigation/g3;

    .line 181
    return-object p0

    .line 182
    :pswitch_18
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 184
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->e()Landroidx/navigation/g3;

    .line 187
    move-result-object p0

    .line 188
    return-object p0

    .line 189
    :pswitch_19
    sget-object p0, Landroidx/navigation/g3;->n:Landroidx/navigation/g3;

    .line 191
    return-object p0

    .line 192
    :pswitch_1a
    sget-object p0, Landroidx/navigation/g3;->d:Landroidx/navigation/g3;

    .line 194
    return-object p0

    .line 195
    :pswitch_1b
    sget-object p0, Landroidx/navigation/g3;->q:Landroidx/navigation/g3;

    .line 197
    return-object p0

    .line 198
    :pswitch_1c
    sget-object p0, Landroidx/navigation/serialization/c;->a:Landroidx/navigation/serialization/c;

    .line 200
    invoke-virtual {p0}, Landroidx/navigation/serialization/c;->i()Landroidx/navigation/g3;

    .line 203
    move-result-object p0

    .line 204
    return-object p0

    .line 19
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 44
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method

.method public static final b(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KType;)Z
    .locals 2
    .param p0    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kType"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 14
    move-result v0

    .line 15
    invoke-interface {p1}, Lkotlin/reflect/KType;->B()Z

    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 21
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/k0;->r(Lkotlin/reflect/KType;)Lkotlinx/serialization/j;

    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 29
    invoke-interface {p1}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 40
    const-string v0, "Cannot find KSerializer for ["

    .line 42
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    const-string p0, "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration."

    .line 54
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object p0

    .line 61
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    throw p1
.end method

.method private static final c(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/serialization/d;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v2, ""

    .line 7
    const/4 v3, 0x0

    .line 8
    const-string v1, "?"

    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lkotlinx/serialization/descriptors/n$b;->a:Lkotlinx/serialization/descriptors/n$b;

    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_0

    .line 34
    sget-object p0, Landroidx/navigation/serialization/d;->ENUM_NULLABLE:Landroidx/navigation/serialization/d;

    .line 36
    return-object p0

    .line 37
    :cond_0
    sget-object p0, Landroidx/navigation/serialization/d;->ENUM:Landroidx/navigation/serialization/d;

    .line 39
    return-object p0

    .line 40
    :cond_1
    const-string v1, "kotlin.Int"

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 48
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_2

    .line 54
    sget-object p0, Landroidx/navigation/serialization/d;->INT_NULLABLE:Landroidx/navigation/serialization/d;

    .line 56
    return-object p0

    .line 57
    :cond_2
    sget-object p0, Landroidx/navigation/serialization/d;->INT:Landroidx/navigation/serialization/d;

    .line 59
    return-object p0

    .line 60
    :cond_3
    const-string v1, "kotlin.Boolean"

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_5

    .line 68
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 71
    move-result p0

    .line 72
    if-eqz p0, :cond_4

    .line 74
    sget-object p0, Landroidx/navigation/serialization/d;->BOOL_NULLABLE:Landroidx/navigation/serialization/d;

    .line 76
    return-object p0

    .line 77
    :cond_4
    sget-object p0, Landroidx/navigation/serialization/d;->BOOL:Landroidx/navigation/serialization/d;

    .line 79
    return-object p0

    .line 80
    :cond_5
    const-string v1, "kotlin.Double"

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_7

    .line 88
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_6

    .line 94
    sget-object p0, Landroidx/navigation/serialization/d;->DOUBLE_NULLABLE:Landroidx/navigation/serialization/d;

    .line 96
    return-object p0

    .line 97
    :cond_6
    sget-object p0, Landroidx/navigation/serialization/d;->DOUBLE:Landroidx/navigation/serialization/d;

    .line 99
    return-object p0

    .line 100
    :cond_7
    const-string v1, "kotlin.Float"

    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_9

    .line 108
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_8

    .line 114
    sget-object p0, Landroidx/navigation/serialization/d;->FLOAT_NULLABLE:Landroidx/navigation/serialization/d;

    .line 116
    return-object p0

    .line 117
    :cond_8
    sget-object p0, Landroidx/navigation/serialization/d;->FLOAT:Landroidx/navigation/serialization/d;

    .line 119
    return-object p0

    .line 120
    :cond_9
    const-string v1, "kotlin.Long"

    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_b

    .line 128
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 131
    move-result p0

    .line 132
    if-eqz p0, :cond_a

    .line 134
    sget-object p0, Landroidx/navigation/serialization/d;->LONG_NULLABLE:Landroidx/navigation/serialization/d;

    .line 136
    return-object p0

    .line 137
    :cond_a
    sget-object p0, Landroidx/navigation/serialization/d;->LONG:Landroidx/navigation/serialization/d;

    .line 139
    return-object p0

    .line 140
    :cond_b
    const-string v1, "kotlin.String"

    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_d

    .line 148
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_c

    .line 154
    sget-object p0, Landroidx/navigation/serialization/d;->STRING_NULLABLE:Landroidx/navigation/serialization/d;

    .line 156
    return-object p0

    .line 157
    :cond_c
    sget-object p0, Landroidx/navigation/serialization/d;->STRING:Landroidx/navigation/serialization/d;

    .line 159
    return-object p0

    .line 160
    :cond_d
    const-string p0, "kotlin.IntArray"

    .line 162
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_e

    .line 168
    sget-object p0, Landroidx/navigation/serialization/d;->INT_ARRAY:Landroidx/navigation/serialization/d;

    .line 170
    return-object p0

    .line 171
    :cond_e
    const-string p0, "kotlin.DoubleArray"

    .line 173
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 176
    move-result p0

    .line 177
    if-eqz p0, :cond_f

    .line 179
    sget-object p0, Landroidx/navigation/serialization/d;->DOUBLE_ARRAY:Landroidx/navigation/serialization/d;

    .line 181
    return-object p0

    .line 182
    :cond_f
    const-string p0, "kotlin.BooleanArray"

    .line 184
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 187
    move-result p0

    .line 188
    if-eqz p0, :cond_10

    .line 190
    sget-object p0, Landroidx/navigation/serialization/d;->BOOL_ARRAY:Landroidx/navigation/serialization/d;

    .line 192
    return-object p0

    .line 193
    :cond_10
    const-string p0, "kotlin.FloatArray"

    .line 195
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 198
    move-result p0

    .line 199
    if-eqz p0, :cond_11

    .line 201
    sget-object p0, Landroidx/navigation/serialization/d;->FLOAT_ARRAY:Landroidx/navigation/serialization/d;

    .line 203
    return-object p0

    .line 204
    :cond_11
    const-string p0, "kotlin.LongArray"

    .line 206
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_12

    .line 212
    sget-object p0, Landroidx/navigation/serialization/d;->LONG_ARRAY:Landroidx/navigation/serialization/d;

    .line 214
    return-object p0

    .line 215
    :cond_12
    const-string p0, "kotlin.Array"

    .line 217
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 220
    move-result p0

    .line 221
    if-eqz p0, :cond_13

    .line 223
    sget-object p0, Landroidx/navigation/serialization/d;->ARRAY:Landroidx/navigation/serialization/d;

    .line 225
    return-object p0

    .line 226
    :cond_13
    const-string p0, "kotlin.collections.ArrayList"

    .line 228
    const/4 v1, 0x0

    .line 229
    const/4 v2, 0x2

    .line 230
    const/4 v3, 0x0

    .line 231
    invoke-static {v0, p0, v1, v2, v3}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 234
    move-result p0

    .line 235
    if-eqz p0, :cond_14

    .line 237
    sget-object p0, Landroidx/navigation/serialization/d;->LIST:Landroidx/navigation/serialization/d;

    .line 239
    return-object p0

    .line 240
    :cond_14
    sget-object p0, Landroidx/navigation/serialization/d;->UNKNOWN:Landroidx/navigation/serialization/d;

    .line 242
    return-object p0
.end method

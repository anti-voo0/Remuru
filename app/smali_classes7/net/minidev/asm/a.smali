.class public Lnet/minidev/asm/a;
.super Ljava/lang/Object;
.source "ASMUtil.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Lorg/objectweb/asm/s;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/objectweb/asm/s;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lorg/objectweb/asm/b0;->B(Ljava/lang/Class;)Lorg/objectweb/asm/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lnet/minidev/asm/a;->b(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V

    .line 8
    return-void
.end method

.method protected static b(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V
    .locals 12

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->A()I

    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 8
    return-void

    .line 9
    :pswitch_0
    const-string v4, "(D)Ljava/lang/Double;"

    .line 11
    const/4 v5, 0x0

    .line 12
    const/16 v1, 0xb8

    .line 14
    const-string v2, "java/lang/Double"

    .line 16
    const-string v3, "valueOf"

    .line 18
    move-object v0, p0

    .line 19
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 22
    return-void

    .line 23
    :pswitch_1
    move-object v6, p0

    .line 24
    const-string v10, "(J)Ljava/lang/Long;"

    .line 26
    const/4 v11, 0x0

    .line 27
    const/16 v7, 0xb8

    .line 29
    const-string v8, "java/lang/Long"

    .line 31
    const-string v9, "valueOf"

    .line 33
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    return-void

    .line 37
    :pswitch_2
    move-object v6, p0

    .line 38
    const-string v10, "(F)Ljava/lang/Float;"

    .line 40
    const/4 v11, 0x0

    .line 41
    const/16 v7, 0xb8

    .line 43
    const-string v8, "java/lang/Float"

    .line 45
    const-string v9, "valueOf"

    .line 47
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 50
    return-void

    .line 51
    :pswitch_3
    move-object v6, p0

    .line 52
    const-string v10, "(I)Ljava/lang/Integer;"

    .line 54
    const/4 v11, 0x0

    .line 55
    const/16 v7, 0xb8

    .line 57
    const-string v8, "java/lang/Integer"

    .line 59
    const-string v9, "valueOf"

    .line 61
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 64
    return-void

    .line 65
    :pswitch_4
    move-object v6, p0

    .line 66
    const-string v10, "(S)Ljava/lang/Short;"

    .line 68
    const/4 v11, 0x0

    .line 69
    const/16 v7, 0xb8

    .line 71
    const-string v8, "java/lang/Short"

    .line 73
    const-string v9, "valueOf"

    .line 75
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 78
    return-void

    .line 79
    :pswitch_5
    move-object v6, p0

    .line 80
    const-string v10, "(B)Ljava/lang/Byte;"

    .line 82
    const/4 v11, 0x0

    .line 83
    const/16 v7, 0xb8

    .line 85
    const-string v8, "java/lang/Byte"

    .line 87
    const-string v9, "valueOf"

    .line 89
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 92
    return-void

    .line 93
    :pswitch_6
    move-object v6, p0

    .line 94
    const-string v10, "(C)Ljava/lang/Character;"

    .line 96
    const/4 v11, 0x0

    .line 97
    const/16 v7, 0xb8

    .line 99
    const-string v8, "java/lang/Character"

    .line 101
    const-string v9, "valueOf"

    .line 103
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 106
    return-void

    .line 107
    :pswitch_7
    move-object v6, p0

    .line 108
    const-string v10, "(Z)Ljava/lang/Boolean;"

    .line 110
    const/4 v11, 0x0

    .line 111
    const/16 v7, 0xb8

    .line 113
    const-string v8, "java/lang/Boolean"

    .line 115
    const-string v9, "valueOf"

    .line 117
    invoke-virtual/range {v6 .. v11}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 120
    return-void

    .line 5
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected static c(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->A()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xc0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 10
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->n()Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v1, p1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 17
    return-void

    .line 18
    :pswitch_0
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->n()Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, v1, p1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 25
    return-void

    .line 26
    :pswitch_1
    const-string p1, "java/lang/Double"

    .line 28
    invoke-virtual {p0, v1, p1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 31
    const-string v6, "()D"

    .line 33
    const/4 v7, 0x0

    .line 34
    const/16 v3, 0xb6

    .line 36
    const-string v4, "java/lang/Double"

    .line 38
    const-string v5, "doubleValue"

    .line 40
    move-object v2, p0

    .line 41
    invoke-virtual/range {v2 .. v7}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 44
    return-void

    .line 45
    :pswitch_2
    move-object v8, p0

    .line 46
    const-string p0, "java/lang/Long"

    .line 48
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 51
    const-string v12, "()J"

    .line 53
    const/4 v13, 0x0

    .line 54
    const/16 v9, 0xb6

    .line 56
    const-string v10, "java/lang/Long"

    .line 58
    const-string v11, "longValue"

    .line 60
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 63
    return-void

    .line 64
    :pswitch_3
    move-object v8, p0

    .line 65
    const-string p0, "java/lang/Float"

    .line 67
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 70
    const-string v12, "()F"

    .line 72
    const/4 v13, 0x0

    .line 73
    const/16 v9, 0xb6

    .line 75
    const-string v10, "java/lang/Float"

    .line 77
    const-string v11, "floatValue"

    .line 79
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 82
    return-void

    .line 83
    :pswitch_4
    move-object v8, p0

    .line 84
    const-string p0, "java/lang/Integer"

    .line 86
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 89
    const-string v12, "()I"

    .line 91
    const/4 v13, 0x0

    .line 92
    const/16 v9, 0xb6

    .line 94
    const-string v10, "java/lang/Integer"

    .line 96
    const-string v11, "intValue"

    .line 98
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 101
    return-void

    .line 102
    :pswitch_5
    move-object v8, p0

    .line 103
    const-string p0, "java/lang/Short"

    .line 105
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 108
    const-string v12, "()S"

    .line 110
    const/4 v13, 0x0

    .line 111
    const/16 v9, 0xb6

    .line 113
    const-string v10, "java/lang/Short"

    .line 115
    const-string v11, "shortValue"

    .line 117
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 120
    return-void

    .line 121
    :pswitch_6
    move-object v8, p0

    .line 122
    const-string p0, "java/lang/Byte"

    .line 124
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 127
    const-string v12, "()B"

    .line 129
    const/4 v13, 0x0

    .line 130
    const/16 v9, 0xb6

    .line 132
    const-string v10, "java/lang/Byte"

    .line 134
    const-string v11, "byteValue"

    .line 136
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 139
    return-void

    .line 140
    :pswitch_7
    move-object v8, p0

    .line 141
    const-string p0, "java/lang/Character"

    .line 143
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 146
    const-string v12, "()C"

    .line 148
    const/4 v13, 0x0

    .line 149
    const/16 v9, 0xb6

    .line 151
    const-string v10, "java/lang/Character"

    .line 153
    const-string v11, "charValue"

    .line 155
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 158
    return-void

    .line 159
    :pswitch_8
    move-object v8, p0

    .line 160
    const-string p0, "java/lang/Boolean"

    .line 162
    invoke-virtual {v8, v1, p0}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 165
    const-string v12, "()Z"

    .line 167
    const/4 v13, 0x0

    .line 168
    const/16 v9, 0xb6

    .line 170
    const-string v10, "java/lang/Boolean"

    .line 172
    const-string v11, "booleanValue"

    .line 174
    invoke-virtual/range {v8 .. v13}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 177
    return-void

    .line 7
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected static d(Lorg/objectweb/asm/s;Lorg/objectweb/asm/b0;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->A()I

    .line 4
    move-result v1

    .line 5
    const-string v2, "java/lang/Number"

    .line 7
    const/16 v3, 0xc0

    .line 9
    packed-switch v1, :pswitch_data_0

    .line 12
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->n()Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0, v3, v1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 19
    return-void

    .line 20
    :pswitch_0
    invoke-virtual {p1}, Lorg/objectweb/asm/b0;->n()Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v3, v1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 27
    return-void

    .line 28
    :pswitch_1
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 31
    const-string v4, "()D"

    .line 33
    const/4 v5, 0x0

    .line 34
    const/16 v1, 0xb6

    .line 36
    const-string v2, "java/lang/Number"

    .line 38
    const-string v3, "doubleValue"

    .line 40
    move-object v0, p0

    .line 41
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 44
    return-void

    .line 45
    :pswitch_2
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 48
    const-string v4, "()J"

    .line 50
    const/4 v5, 0x0

    .line 51
    const/16 v1, 0xb6

    .line 53
    const-string v2, "java/lang/Number"

    .line 55
    const-string v3, "longValue"

    .line 57
    move-object v0, p0

    .line 58
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 61
    return-void

    .line 62
    :pswitch_3
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 65
    const-string v4, "()F"

    .line 67
    const/4 v5, 0x0

    .line 68
    const/16 v1, 0xb6

    .line 70
    const-string v2, "java/lang/Number"

    .line 72
    const-string v3, "floatValue"

    .line 74
    move-object v0, p0

    .line 75
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 78
    return-void

    .line 79
    :pswitch_4
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 82
    const-string v4, "()I"

    .line 84
    const/4 v5, 0x0

    .line 85
    const/16 v1, 0xb6

    .line 87
    const-string v2, "java/lang/Number"

    .line 89
    const-string v3, "intValue"

    .line 91
    move-object v0, p0

    .line 92
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 95
    return-void

    .line 96
    :pswitch_5
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 99
    const-string v4, "()S"

    .line 101
    const/4 v5, 0x0

    .line 102
    const/16 v1, 0xb6

    .line 104
    const-string v2, "java/lang/Number"

    .line 106
    const-string v3, "shortValue"

    .line 108
    move-object v0, p0

    .line 109
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 112
    return-void

    .line 113
    :pswitch_6
    invoke-virtual {p0, v3, v2}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 116
    const-string v4, "()B"

    .line 118
    const/4 v5, 0x0

    .line 119
    const/16 v1, 0xb6

    .line 121
    const-string v2, "java/lang/Number"

    .line 123
    const-string v3, "byteValue"

    .line 125
    move-object v0, p0

    .line 126
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 129
    return-void

    .line 130
    :pswitch_7
    const-string v1, "java/lang/Character"

    .line 132
    invoke-virtual {p0, v3, v1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 135
    const-string v4, "()C"

    .line 137
    const/4 v5, 0x0

    .line 138
    const/16 v1, 0xb6

    .line 140
    const-string v2, "java/lang/Character"

    .line 142
    const-string v3, "charValue"

    .line 144
    move-object v0, p0

    .line 145
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 148
    return-void

    .line 149
    :pswitch_8
    const-string v1, "java/lang/Boolean"

    .line 151
    invoke-virtual {p0, v3, v1}, Lorg/objectweb/asm/s;->E(ILjava/lang/String;)V

    .line 154
    const-string v4, "()Z"

    .line 156
    const/4 v5, 0x0

    .line 157
    const/16 v1, 0xb6

    .line 159
    const-string v2, "java/lang/Boolean"

    .line 161
    const-string v3, "booleanValue"

    .line 163
    move-object v0, p0

    .line 164
    invoke-virtual/range {v0 .. v5}, Lorg/objectweb/asm/s;->w(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 167
    return-void

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static e(Ljava/lang/Class;Lnet/minidev/asm/j;)[Lnet/minidev/asm/b;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lnet/minidev/asm/j;",
            ")[",
            "Lnet/minidev/asm/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    if-nez p1, :cond_0

    .line 8
    sget-object p1, Lnet/minidev/asm/c;->a:Lnet/minidev/asm/c;

    .line 10
    :cond_0
    :goto_0
    const-class v1, Ljava/lang/Object;

    .line 12
    if-eq p0, v1, :cond_4

    .line 14
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 17
    move-result-object v1

    .line 18
    array-length v2, v1

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_1
    if-ge v3, v2, :cond_3

    .line 22
    aget-object v4, v1, v3

    .line 24
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    new-instance v6, Lnet/minidev/asm/b;

    .line 37
    invoke-direct {v6, p0, v4, p1}, Lnet/minidev/asm/b;-><init>(Ljava/lang/Class;Ljava/lang/reflect/Field;Lnet/minidev/asm/j;)V

    .line 40
    invoke-virtual {v6}, Lnet/minidev/asm/b;->h()Z

    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_2

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 56
    move-result-object p0

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 65
    move-result p1

    .line 66
    new-array p1, p1, [Lnet/minidev/asm/b;

    .line 68
    invoke-interface {p0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 71
    move-result-object p0

    .line 72
    check-cast p0, [Lnet/minidev/asm/b;

    .line 74
    return-object p0
.end method

.method public static f(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, v0, 0x3

    .line 7
    new-array v1, v1, [C

    .line 9
    const/16 v2, 0x67

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-char v2, v1, v3

    .line 14
    const/16 v2, 0x65

    .line 16
    const/4 v4, 0x1

    .line 17
    aput-char v2, v1, v4

    .line 19
    const/4 v2, 0x2

    .line 20
    const/16 v5, 0x74

    .line 22
    aput-char v5, v1, v2

    .line 24
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 27
    move-result v2

    .line 28
    const/16 v3, 0x61

    .line 30
    if-lt v2, v3, :cond_0

    .line 32
    const/16 v3, 0x7a

    .line 34
    if-gt v2, v3, :cond_0

    .line 36
    add-int/lit8 v2, v2, -0x20

    .line 38
    int-to-char v2, v2

    .line 39
    :cond_0
    const/4 v3, 0x3

    .line 40
    aput-char v2, v1, v3

    .line 42
    :goto_0
    if-ge v4, v0, :cond_1

    .line 44
    add-int/lit8 v2, v4, 0x3

    .line 46
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 49
    move-result v3

    .line 50
    aput-char v3, v1, v2

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p0, Ljava/lang/String;

    .line 57
    invoke-direct {p0, v1}, Ljava/lang/String;-><init>([C)V

    .line 60
    return-object p0
.end method

.method public static g(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, v0, 0x2

    .line 7
    new-array v1, v1, [C

    .line 9
    const/16 v2, 0x69

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-char v2, v1, v3

    .line 14
    const/16 v2, 0x73

    .line 16
    const/4 v4, 0x1

    .line 17
    aput-char v2, v1, v4

    .line 19
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x61

    .line 25
    if-lt v2, v3, :cond_0

    .line 27
    const/16 v3, 0x7a

    .line 29
    if-gt v2, v3, :cond_0

    .line 31
    add-int/lit8 v2, v2, -0x20

    .line 33
    int-to-char v2, v2

    .line 34
    :cond_0
    const/4 v3, 0x2

    .line 35
    aput-char v2, v1, v3

    .line 37
    :goto_0
    if-ge v4, v0, :cond_1

    .line 39
    add-int/lit8 v2, v4, 0x2

    .line 41
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 44
    move-result v3

    .line 45
    aput-char v3, v1, v2

    .line 47
    add-int/lit8 v4, v4, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/String;

    .line 52
    invoke-direct {p0, v1}, Ljava/lang/String;-><init>([C)V

    .line 55
    return-object p0
.end method

.method public static h(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, v0, 0x3

    .line 7
    new-array v1, v1, [C

    .line 9
    const/16 v2, 0x73

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-char v2, v1, v3

    .line 14
    const/16 v2, 0x65

    .line 16
    const/4 v4, 0x1

    .line 17
    aput-char v2, v1, v4

    .line 19
    const/4 v2, 0x2

    .line 20
    const/16 v5, 0x74

    .line 22
    aput-char v5, v1, v2

    .line 24
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 27
    move-result v2

    .line 28
    const/16 v3, 0x61

    .line 30
    if-lt v2, v3, :cond_0

    .line 32
    const/16 v3, 0x7a

    .line 34
    if-gt v2, v3, :cond_0

    .line 36
    add-int/lit8 v2, v2, -0x20

    .line 38
    int-to-char v2, v2

    .line 39
    :cond_0
    const/4 v3, 0x3

    .line 40
    aput-char v2, v1, v3

    .line 42
    :goto_0
    if-ge v4, v0, :cond_1

    .line 44
    add-int/lit8 v2, v4, 0x3

    .line 46
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 49
    move-result v3

    .line 50
    aput-char v3, v1, v2

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p0, Ljava/lang/String;

    .line 57
    invoke-direct {p0, v1}, Ljava/lang/String;-><init>([C)V

    .line 60
    return-object p0
.end method

.method public static i(I)[Lorg/objectweb/asm/r;
    .locals 3

    .prologue
    .line 1
    new-array v0, p0, [Lorg/objectweb/asm/r;

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    if-ge v1, p0, :cond_0

    .line 6
    new-instance v2, Lorg/objectweb/asm/r;

    .line 8
    invoke-direct {v2}, Lorg/objectweb/asm/r;-><init>()V

    .line 11
    aput-object v2, v0, v1

    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0
.end method

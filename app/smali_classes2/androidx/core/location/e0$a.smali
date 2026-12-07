.class Landroidx/core/location/e0$a;
.super Ljava/lang/Object;
.source "LocationRequestCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/location/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field private static a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static b:Ljava/lang/reflect/Method;

.field private static c:Ljava/lang/reflect/Method;

.field private static d:Ljava/lang/reflect/Method;

.field private static e:Ljava/lang/reflect/Method;

.field private static f:Ljava/lang/reflect/Method;


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/core/location/e0;Ljava/lang/String;)Ljava/lang/Object;
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 4
    if-nez v1, :cond_0

    .line 6
    const-string v1, "android.location.LocationRequest"

    .line 8
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 11
    move-result-object v1

    .line 12
    sput-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 14
    :cond_0
    sget-object v1, Landroidx/core/location/e0$a;->b:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez v1, :cond_1

    .line 21
    :try_start_1
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 23
    const-string v4, "createFromDeprecatedProvider"

    .line 25
    const-class v5, Ljava/lang/String;

    .line 27
    sget-object v6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 29
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 31
    filled-new-array {v5, v2, v6, v7}, [Ljava/lang/Class;

    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v1, v4, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 38
    move-result-object v1

    .line 39
    sput-object v1, Landroidx/core/location/e0$a;->b:Ljava/lang/reflect/Method;

    .line 41
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 44
    :cond_1
    sget-object v1, Landroidx/core/location/e0$a;->b:Ljava/lang/reflect/Method;

    .line 46
    iget-wide v4, p0, Landroidx/core/location/e0;->b:J

    .line 48
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object v4

    .line 52
    iget v5, p0, Landroidx/core/location/e0;->f:F

    .line 54
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    move-result-object v5

    .line 58
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 60
    filled-new-array {p1, v4, v5, v6}, [Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1, v0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-nez p1, :cond_2

    .line 70
    return-object v0

    .line 71
    :cond_2
    sget-object v1, Landroidx/core/location/e0$a;->c:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 75
    if-nez v1, :cond_3

    .line 77
    :try_start_2
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 79
    const-string v5, "setQuality"

    .line 81
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 88
    move-result-object v1

    .line 89
    sput-object v1, Landroidx/core/location/e0$a;->c:Ljava/lang/reflect/Method;

    .line 91
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 94
    :cond_3
    sget-object v1, Landroidx/core/location/e0$a;->c:Ljava/lang/reflect/Method;

    .line 96
    iget v5, p0, Landroidx/core/location/e0;->a:I

    .line 98
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    move-result-object v5

    .line 102
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v1, p1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    sget-object v1, Landroidx/core/location/e0$a;->d:Ljava/lang/reflect/Method;

    .line 111
    if-nez v1, :cond_4

    .line 113
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 115
    const-string v5, "setFastestInterval"

    .line 117
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 124
    move-result-object v1

    .line 125
    sput-object v1, Landroidx/core/location/e0$a;->d:Ljava/lang/reflect/Method;

    .line 127
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 130
    :cond_4
    sget-object v1, Landroidx/core/location/e0$a;->d:Ljava/lang/reflect/Method;

    .line 132
    invoke-virtual {p0}, Landroidx/core/location/e0;->f()J

    .line 135
    move-result-wide v5

    .line 136
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    move-result-object v5

    .line 140
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v1, p1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    iget v1, p0, Landroidx/core/location/e0;->e:I

    .line 149
    const v5, 0x7fffffff

    .line 152
    if-ge v1, v5, :cond_6

    .line 154
    sget-object v1, Landroidx/core/location/e0$a;->e:Ljava/lang/reflect/Method;

    .line 156
    if-nez v1, :cond_5

    .line 158
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 160
    const-string v5, "setNumUpdates"

    .line 162
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v1, v5, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 169
    move-result-object v1

    .line 170
    sput-object v1, Landroidx/core/location/e0$a;->e:Ljava/lang/reflect/Method;

    .line 172
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 175
    :cond_5
    sget-object v1, Landroidx/core/location/e0$a;->e:Ljava/lang/reflect/Method;

    .line 177
    iget v4, p0, Landroidx/core/location/e0;->e:I

    .line 179
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    move-result-object v4

    .line 183
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 186
    move-result-object v4

    .line 187
    invoke-virtual {v1, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    :cond_6
    iget-wide v4, p0, Landroidx/core/location/e0;->d:J

    .line 192
    const-wide v6, 0x7fffffffffffffffL

    .line 197
    cmp-long v1, v4, v6

    .line 199
    if-gez v1, :cond_8

    .line 201
    sget-object v1, Landroidx/core/location/e0$a;->f:Ljava/lang/reflect/Method;

    .line 203
    if-nez v1, :cond_7

    .line 205
    sget-object v1, Landroidx/core/location/e0$a;->a:Ljava/lang/Class;

    .line 207
    const-string v4, "setExpireIn"

    .line 209
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v1, v4, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 216
    move-result-object v1

    .line 217
    sput-object v1, Landroidx/core/location/e0$a;->f:Ljava/lang/reflect/Method;

    .line 219
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 222
    :cond_7
    sget-object v1, Landroidx/core/location/e0$a;->f:Ljava/lang/reflect/Method;

    .line 224
    iget-wide v2, p0, Landroidx/core/location/e0;->d:J

    .line 226
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 229
    move-result-object p0

    .line 230
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {v1, p1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 237
    :cond_8
    return-object p1

    .line 238
    :catch_0
    return-object v0
.end method

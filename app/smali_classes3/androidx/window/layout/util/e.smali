.class final Landroidx/window/layout/util/e;
.super Ljava/lang/Object;
.source "BoundsHelper.kt"

# interfaces
.implements Landroidx/window/layout/util/b;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1c
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/window/layout/util/e;",
        "Landroidx/window/layout/util/b;",
        "<init>",
        "()V",
        "Landroid/app/Activity;",
        "activity",
        "Landroid/graphics/Rect;",
        "a",
        "(Landroid/app/Activity;)Landroid/graphics/Rect;",
        "Landroid/content/Context;",
        "context",
        "b",
        "(Landroid/content/Context;)Landroid/graphics/Rect;",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Landroidx/window/layout/util/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/util/e;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/util/e;->b:Landroidx/window/layout/util/e;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/app/Activity;)Landroid/graphics/Rect;
    .locals 9
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection",
            "BlockedPrivateApi"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    .line 8
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 18
    move-result-object v1

    .line 19
    :try_start_0
    const-class v2, Landroid/content/res/Configuration;

    .line 21
    const-string v3, "windowConfiguration"

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Landroidx/window/layout/util/a;->a:Landroidx/window/layout/util/a;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-virtual {p1}, Landroid/app/Activity;->isInMultiWindowMode()Z

    .line 43
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    const-string v3, "null cannot be cast to non-null type android.graphics.Rect"

    .line 46
    const/4 v4, 0x0

    .line 47
    if-eqz v2, :cond_0

    .line 49
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    move-result-object v2

    .line 53
    const-string v5, "getBounds"

    .line 55
    invoke-virtual {v2, v5, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    check-cast v1, Landroid/graphics/Rect;

    .line 68
    invoke-virtual {v0, v1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 71
    goto :goto_2

    .line 72
    :catch_0
    move-exception v1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    move-result-object v2

    .line 78
    const-string v5, "getAppBounds"

    .line 80
    invoke-virtual {v2, v5, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v2, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    move-result-object v1

    .line 88
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    check-cast v1, Landroid/graphics/Rect;

    .line 93
    invoke-virtual {v0, v1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 96
    goto :goto_2

    .line 97
    :goto_0
    instance-of v2, v1, Ljava/lang/NoSuchFieldException;

    .line 99
    if-nez v2, :cond_2

    .line 101
    instance-of v2, v1, Ljava/lang/NoSuchMethodException;

    .line 103
    if-nez v2, :cond_2

    .line 105
    instance-of v2, v1, Ljava/lang/IllegalAccessException;

    .line 107
    if-nez v2, :cond_2

    .line 109
    instance-of v2, v1, Ljava/lang/reflect/InvocationTargetException;

    .line 111
    if-eqz v2, :cond_1

    .line 113
    goto :goto_1

    .line 114
    :cond_1
    throw v1

    .line 115
    :cond_2
    :goto_1
    sget-object v1, Landroidx/window/layout/util/b;->a:Landroidx/window/layout/util/b$a;

    .line 117
    invoke-virtual {v1}, Landroidx/window/layout/util/b$a;->b()Ljava/lang/String;

    .line 120
    invoke-static {p1, v0}, Landroidx/window/layout/util/j;->c(Landroid/app/Activity;Landroid/graphics/Rect;)V

    .line 123
    :goto_2
    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 130
    move-result-object v1

    .line 131
    new-instance v2, Landroid/graphics/Point;

    .line 133
    invoke-direct {v2}, Landroid/graphics/Point;-><init>()V

    .line 136
    invoke-virtual {v1, v2}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 139
    sget-object v3, Landroidx/window/layout/util/a;->a:Landroidx/window/layout/util/a;

    .line 141
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    invoke-virtual {p1}, Landroid/app/Activity;->isInMultiWindowMode()Z

    .line 147
    move-result v4

    .line 148
    const/4 v5, 0x0

    .line 149
    if-nez v4, :cond_5

    .line 151
    invoke-static {p1}, Landroidx/window/layout/util/j;->b(Landroid/content/Context;)I

    .line 154
    move-result v4

    .line 155
    iget v6, v0, Landroid/graphics/Rect;->bottom:I

    .line 157
    add-int v7, v6, v4

    .line 159
    iget v8, v2, Landroid/graphics/Point;->y:I

    .line 161
    if-ne v7, v8, :cond_3

    .line 163
    add-int/2addr v6, v4

    .line 164
    iput v6, v0, Landroid/graphics/Rect;->bottom:I

    .line 166
    goto :goto_3

    .line 167
    :cond_3
    iget v6, v0, Landroid/graphics/Rect;->right:I

    .line 169
    add-int v7, v6, v4

    .line 171
    iget v8, v2, Landroid/graphics/Point;->x:I

    .line 173
    if-ne v7, v8, :cond_4

    .line 175
    add-int/2addr v6, v4

    .line 176
    iput v6, v0, Landroid/graphics/Rect;->right:I

    .line 178
    goto :goto_3

    .line 179
    :cond_4
    iget v6, v0, Landroid/graphics/Rect;->left:I

    .line 181
    if-ne v6, v4, :cond_5

    .line 183
    iput v5, v0, Landroid/graphics/Rect;->left:I

    .line 185
    :cond_5
    :goto_3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 188
    move-result v4

    .line 189
    iget v6, v2, Landroid/graphics/Point;->x:I

    .line 191
    if-lt v4, v6, :cond_6

    .line 193
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 196
    move-result v4

    .line 197
    iget v6, v2, Landroid/graphics/Point;->y:I

    .line 199
    if-ge v4, v6, :cond_a

    .line 201
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    invoke-virtual {p1}, Landroid/app/Activity;->isInMultiWindowMode()Z

    .line 207
    move-result p1

    .line 208
    if-nez p1, :cond_a

    .line 210
    invoke-static {v1}, Landroidx/window/layout/util/j;->a(Landroid/view/Display;)Landroid/view/DisplayCutout;

    .line 213
    move-result-object p1

    .line 214
    if-eqz p1, :cond_a

    .line 216
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 218
    sget-object v3, Landroidx/window/layout/util/s;->a:Landroidx/window/layout/util/s;

    .line 220
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    invoke-static {p1}, Landroidx/window/layout/util/p;->a(Landroid/view/DisplayCutout;)I

    .line 226
    move-result v4

    .line 227
    if-ne v1, v4, :cond_7

    .line 229
    iput v5, v0, Landroid/graphics/Rect;->left:I

    .line 231
    :cond_7
    iget v1, v2, Landroid/graphics/Point;->x:I

    .line 233
    iget v4, v0, Landroid/graphics/Rect;->right:I

    .line 235
    sub-int/2addr v1, v4

    .line 236
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    invoke-static {p1}, Landroidx/window/layout/util/r;->a(Landroid/view/DisplayCutout;)I

    .line 242
    move-result v4

    .line 243
    if-ne v1, v4, :cond_8

    .line 245
    iget v1, v0, Landroid/graphics/Rect;->right:I

    .line 247
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 250
    invoke-static {p1}, Landroidx/window/layout/util/r;->a(Landroid/view/DisplayCutout;)I

    .line 253
    move-result v4

    .line 254
    add-int/2addr v4, v1

    .line 255
    iput v4, v0, Landroid/graphics/Rect;->right:I

    .line 257
    :cond_8
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 259
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    invoke-static {p1}, Landroidx/window/layout/util/o;->a(Landroid/view/DisplayCutout;)I

    .line 265
    move-result v4

    .line 266
    if-ne v1, v4, :cond_9

    .line 268
    iput v5, v0, Landroid/graphics/Rect;->top:I

    .line 270
    :cond_9
    iget v1, v2, Landroid/graphics/Point;->y:I

    .line 272
    iget v2, v0, Landroid/graphics/Rect;->bottom:I

    .line 274
    sub-int/2addr v1, v2

    .line 275
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    invoke-static {p1}, Landroidx/window/layout/util/q;->a(Landroid/view/DisplayCutout;)I

    .line 281
    move-result v2

    .line 282
    if-ne v1, v2, :cond_a

    .line 284
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 286
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    invoke-static {p1}, Landroidx/window/layout/util/q;->a(Landroid/view/DisplayCutout;)I

    .line 292
    move-result p1

    .line 293
    add-int/2addr p1, v1

    .line 294
    iput p1, v0, Landroid/graphics/Rect;->bottom:I

    .line 296
    :cond_a
    return-object v0
.end method

.method public b(Landroid/content/Context;)Landroid/graphics/Rect;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/d;->b:Landroidx/window/layout/util/d;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/window/layout/util/d;->b(Landroid/content/Context;)Landroid/graphics/Rect;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

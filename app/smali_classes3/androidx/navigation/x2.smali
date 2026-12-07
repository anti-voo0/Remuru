.class public final Landroidx/navigation/x2;
.super Ljava/lang/Object;
.source "NavInflater.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/x2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavInflater.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 4 Context.kt\nandroidx/core/content/ContextKt\n+ 5 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 8 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,367:1\n1#2:368\n1#2:408\n233#3,3:369\n233#3,3:372\n233#3,3:375\n233#3,3:378\n52#4,8:381\n60#4:412\n27#5:389\n46#5:390\n32#5,4:391\n31#5,7:401\n126#6:395\n153#6,3:396\n37#7,2:399\n106#8:409\n90#8:411\n46#9:410\n*S KotlinDebug\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n*L\n314#1:408\n112#1:369,3\n130#1:372,3\n146#1:375,3\n263#1:378,3\n297#1:381,8\n297#1:412\n314#1:389\n314#1:390\n314#1:391,4\n314#1:401,7\n314#1:395\n314#1:396,3\n314#1:399,2\n314#1:409\n334#1:411\n314#1:410\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J3\u0010\u001a\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00082\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010 \u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008 \u0010!J7\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0019\u0010%\u001a\u00020$2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010(\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/navigation/x2;",
        "",
        "Landroid/content/Context;",
        "context",
        "Landroidx/navigation/u3;",
        "navigatorProvider",
        "<init>",
        "(Landroid/content/Context;Landroidx/navigation/u3;)V",
        "Landroid/content/res/Resources;",
        "res",
        "Landroid/content/res/XmlResourceParser;",
        "parser",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "graphResId",
        "Landroidx/navigation/a2;",
        "a",
        "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/a2;",
        "dest",
        "",
        "f",
        "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;I)V",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "savedState",
        "e",
        "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V",
        "Landroid/content/res/TypedArray;",
        "Landroidx/navigation/k0;",
        "d",
        "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/k0;",
        "g",
        "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;)V",
        "c",
        "(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V",
        "Landroidx/navigation/g2;",
        "b",
        "(I)Landroidx/navigation/g2;",
        "Landroid/content/Context;",
        "Landroidx/navigation/u3;",
        "navigation-runtime_release"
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
        "SMAP\nNavInflater.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 4 Context.kt\nandroidx/core/content/ContextKt\n+ 5 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 8 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,367:1\n1#2:368\n1#2:408\n233#3,3:369\n233#3,3:372\n233#3,3:375\n233#3,3:378\n52#4,8:381\n60#4:412\n27#5:389\n46#5:390\n32#5,4:391\n31#5,7:401\n126#6:395\n153#6,3:396\n37#7,2:399\n106#8:409\n90#8:411\n46#9:410\n*S KotlinDebug\n*F\n+ 1 NavInflater.android.kt\nandroidx/navigation/NavInflater\n*L\n314#1:408\n112#1:369,3\n130#1:372,3\n146#1:375,3\n263#1:378,3\n297#1:381,8\n297#1:412\n314#1:389\n314#1:390\n314#1:391,4\n314#1:401,7\n314#1:395\n314#1:396,3\n314#1:399,2\n314#1:409\n334#1:411\n314#1:410\n*E\n"
    }
.end annotation


# static fields
.field public static final c:Landroidx/navigation/x2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:Ljava/lang/String;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroid/util/TypedValue;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/navigation/u3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "argument"

    sput-object v0, Landroidx/navigation/x2;->d:Ljava/lang/String;

    const-string v0, "deepLink"

    sput-object v0, Landroidx/navigation/x2;->e:Ljava/lang/String;

    const-string v0, "action"

    sput-object v0, Landroidx/navigation/x2;->f:Ljava/lang/String;

    const-string v0, "include"

    sput-object v0, Landroidx/navigation/x2;->g:Ljava/lang/String;

    const-string v0, "${applicationId}"

    sput-object v0, Landroidx/navigation/x2;->h:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/navigation/x2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 8
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 10
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 13
    sput-object v0, Landroidx/navigation/x2;->i:Ljava/lang/ThreadLocal;

    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/navigation/u3;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "navigatorProvider"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 16
    iput-object p2, p0, Landroidx/navigation/x2;->b:Landroidx/navigation/u3;

    .line 18
    return-void
.end method

.method private final a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/a2;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/x2;->b:Landroidx/navigation/u3;

    .line 3
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "getName(...)"

    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-virtual {v0, v1}, Landroidx/navigation/u3;->f(Ljava/lang/String;)Landroidx/navigation/t3;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/navigation/t3;->c()Landroidx/navigation/a2;

    .line 19
    move-result-object v3

    .line 20
    iget-object v0, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 22
    invoke-virtual {v3, v0, p3}, Landroidx/navigation/a2;->e0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 25
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 28
    move-result v0

    .line 29
    const/4 v7, 0x1

    .line 30
    add-int/2addr v0, v7

    .line 31
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 34
    move-result v1

    .line 35
    if-eq v1, v7, :cond_0

    .line 37
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 40
    move-result v2

    .line 41
    if-ge v2, v0, :cond_1

    .line 43
    const/4 v4, 0x3

    .line 44
    if-eq v1, v4, :cond_0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move-object v1, p0

    .line 48
    goto/16 :goto_3

    .line 50
    :cond_1
    :goto_1
    const/4 v4, 0x2

    .line 51
    if-eq v1, v4, :cond_2

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    if-le v2, v0, :cond_3

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 60
    move-result-object v8

    .line 61
    const-string v1, "argument"

    .line 63
    invoke-virtual {v1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_4

    .line 69
    invoke-direct {p0, p1, v3, p3, p4}, Landroidx/navigation/x2;->f(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;I)V

    .line 72
    goto :goto_0

    .line 73
    :cond_4
    const-string v1, "deepLink"

    .line 75
    invoke-virtual {v1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_5

    .line 81
    invoke-direct {p0, p1, v3, p3}, Landroidx/navigation/x2;->g(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;)V

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    const-string v1, "action"

    .line 87
    invoke-virtual {v1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_6

    .line 93
    move-object v1, p0

    .line 94
    move-object v2, p1

    .line 95
    move-object v5, p2

    .line 96
    move-object v4, p3

    .line 97
    move v6, p4

    .line 98
    invoke-direct/range {v1 .. v6}, Landroidx/navigation/x2;->c(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V

    .line 101
    goto :goto_0

    .line 102
    :cond_6
    move-object v1, p0

    .line 103
    move-object v2, p1

    .line 104
    move-object v5, p2

    .line 105
    move-object v4, p3

    .line 106
    move v6, p4

    .line 107
    const-string p1, "include"

    .line 109
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_8

    .line 115
    instance-of p1, v3, Landroidx/navigation/g2;

    .line 117
    if-eqz p1, :cond_8

    .line 119
    sget-object p1, Landroidx/navigation/b4$c;->i:[I

    .line 121
    invoke-virtual {v2, v4, p1}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 124
    move-result-object p1

    .line 125
    const-string p2, "obtainAttributes(...)"

    .line 127
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    sget p2, Landroidx/navigation/b4$c;->j:I

    .line 132
    const/4 p3, 0x0

    .line 133
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 136
    move-result p2

    .line 137
    move-object p3, v3

    .line 138
    check-cast p3, Landroidx/navigation/g2;

    .line 140
    invoke-virtual {p0, p2}, Landroidx/navigation/x2;->b(I)Landroidx/navigation/g2;

    .line 143
    move-result-object p2

    .line 144
    invoke-virtual {p3, p2}, Landroidx/navigation/g2;->w0(Landroidx/navigation/a2;)V

    .line 147
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 152
    :cond_7
    :goto_2
    move-object p1, v2

    .line 153
    move-object p3, v4

    .line 154
    move-object p2, v5

    .line 155
    move p4, v6

    .line 156
    goto :goto_0

    .line 157
    :cond_8
    instance-of p1, v3, Landroidx/navigation/g2;

    .line 159
    if-eqz p1, :cond_7

    .line 161
    move-object p1, v3

    .line 162
    check-cast p1, Landroidx/navigation/g2;

    .line 164
    invoke-direct {p0, v2, v5, v4, v6}, Landroidx/navigation/x2;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/a2;

    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2}, Landroidx/navigation/g2;->w0(Landroidx/navigation/a2;)V

    .line 171
    goto :goto_2

    .line 172
    :goto_3
    return-object v3
.end method

.method private final c(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 3
    sget-object v1, Ld3/a$b;->a:[I

    .line 5
    const-string v2, "NavAction"

    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, p3, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    move-result-object v0

    .line 15
    sget v1, Ld3/a$b;->b:I

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 20
    move-result v1

    .line 21
    sget v3, Ld3/a$b;->c:I

    .line 23
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 26
    move-result v5

    .line 27
    new-instance v4, Landroidx/navigation/f0;

    .line 29
    const/4 v8, 0x6

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-direct/range {v4 .. v9}, Landroidx/navigation/f0;-><init>(ILandroidx/navigation/y2;Landroid/os/Bundle;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 36
    new-instance v3, Landroidx/navigation/y2$a;

    .line 38
    invoke-direct {v3}, Landroidx/navigation/y2$a;-><init>()V

    .line 41
    sget v5, Ld3/a$b;->f:I

    .line 43
    invoke-virtual {v0, v5, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 46
    move-result v5

    .line 47
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->d(Z)Landroidx/navigation/y2$a;

    .line 50
    sget v5, Ld3/a$b;->l:I

    .line 52
    invoke-virtual {v0, v5, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 55
    move-result v5

    .line 56
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->v(Z)Landroidx/navigation/y2$a;

    .line 59
    sget v5, Ld3/a$b;->i:I

    .line 61
    const/4 v6, -0x1

    .line 62
    invoke-virtual {v0, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 65
    move-result v5

    .line 66
    sget v7, Ld3/a$b;->j:I

    .line 68
    invoke-virtual {v0, v7, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 71
    move-result v7

    .line 72
    sget v8, Ld3/a$b;->k:I

    .line 74
    invoke-virtual {v0, v8, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 77
    move-result v8

    .line 78
    invoke-virtual {v3, v5, v7, v8}, Landroidx/navigation/y2$a;->h(IZZ)Landroidx/navigation/y2$a;

    .line 81
    sget v5, Ld3/a$b;->d:I

    .line 83
    invoke-virtual {v0, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 86
    move-result v5

    .line 87
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->b(I)Landroidx/navigation/y2$a;

    .line 90
    sget v5, Ld3/a$b;->e:I

    .line 92
    invoke-virtual {v0, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 95
    move-result v5

    .line 96
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->c(I)Landroidx/navigation/y2$a;

    .line 99
    sget v5, Ld3/a$b;->g:I

    .line 101
    invoke-virtual {v0, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 104
    move-result v5

    .line 105
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->e(I)Landroidx/navigation/y2$a;

    .line 108
    sget v5, Ld3/a$b;->h:I

    .line 110
    invoke-virtual {v0, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 113
    move-result v5

    .line 114
    invoke-virtual {v3, v5}, Landroidx/navigation/y2$a;->f(I)Landroidx/navigation/y2$a;

    .line 117
    invoke-virtual {v3}, Landroidx/navigation/y2$a;->a()Landroidx/navigation/y2;

    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v4, v3}, Landroidx/navigation/f0;->e(Landroidx/navigation/y2;)V

    .line 124
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 127
    new-array v2, v2, [Lkotlin/Pair;

    .line 129
    array-length v3, v2

    .line 130
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 133
    move-result-object v2

    .line 134
    check-cast v2, [Lkotlin/Pair;

    .line 136
    invoke-static {v2}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 139
    move-result-object v2

    .line 140
    invoke-interface {p4}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 143
    move-result v3

    .line 144
    const/4 v5, 0x1

    .line 145
    add-int/2addr v3, v5

    .line 146
    :cond_0
    :goto_0
    invoke-interface {p4}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 149
    move-result v6

    .line 150
    if-eq v6, v5, :cond_4

    .line 152
    invoke-interface {p4}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 155
    move-result v7

    .line 156
    if-ge v7, v3, :cond_1

    .line 158
    const/4 v8, 0x3

    .line 159
    if-eq v6, v8, :cond_4

    .line 161
    :cond_1
    const/4 v8, 0x2

    .line 162
    if-eq v6, v8, :cond_2

    .line 164
    goto :goto_0

    .line 165
    :cond_2
    if-le v7, v3, :cond_3

    .line 167
    goto :goto_0

    .line 168
    :cond_3
    invoke-interface {p4}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 171
    move-result-object v6

    .line 172
    const-string v7, "argument"

    .line 174
    invoke-virtual {v7, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 177
    move-result v6

    .line 178
    if-eqz v6, :cond_0

    .line 180
    invoke-direct {p0, p1, v2, p3, p5}, Landroidx/navigation/x2;->e(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V

    .line 183
    goto :goto_0

    .line 184
    :cond_4
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 187
    move-result p1

    .line 188
    if-nez p1, :cond_5

    .line 190
    invoke-virtual {v4, v2}, Landroidx/navigation/f0;->d(Landroid/os/Bundle;)V

    .line 193
    :cond_5
    invoke-virtual {p2, v1, v4}, Landroidx/navigation/a2;->l0(ILandroidx/navigation/f0;)V

    .line 196
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 199
    return-void
.end method

.method private final d(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/k0;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/k0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget v1, Ld3/a$b;->q:I

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/navigation/k0$a;->c(Z)Landroidx/navigation/k0$a;

    .line 16
    sget-object v1, Landroidx/navigation/x2;->i:Ljava/lang/ThreadLocal;

    .line 18
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroid/util/TypedValue;

    .line 24
    if-nez v3, :cond_0

    .line 26
    new-instance v3, Landroid/util/TypedValue;

    .line 28
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 31
    invoke-virtual {v1, v3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 34
    :cond_0
    move-object v5, v3

    .line 35
    sget v1, Ld3/a$b;->p:I

    .line 37
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 40
    move-result-object v8

    .line 41
    const/4 v1, 0x0

    .line 42
    if-eqz v8, :cond_1

    .line 44
    sget-object v3, Landroidx/navigation/g3;->c:Landroidx/navigation/g3$b;

    .line 46
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 49
    move-result-object p3

    .line 50
    invoke-virtual {v3, v8, p3}, Landroidx/navigation/g3$b;->a(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 53
    move-result-object p3

    .line 54
    move-object v6, p3

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object v6, v1

    .line 57
    :goto_0
    sget p3, Ld3/a$b;->o:I

    .line 59
    invoke-virtual {p1, p3, v5}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 62
    move-result p3

    .line 63
    if-eqz p3, :cond_10

    .line 65
    sget-object p3, Landroidx/navigation/g3;->e:Landroidx/navigation/g3;

    .line 67
    const-string v1, "\' for "

    .line 69
    const-string v3, "unsupported value \'"

    .line 71
    const/16 v4, 0x10

    .line 73
    if-ne v6, p3, :cond_4

    .line 75
    iget p1, v5, Landroid/util/TypedValue;->resourceId:I

    .line 77
    if-eqz p1, :cond_2

    .line 79
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object p1

    .line 83
    :goto_1
    move-object v1, p1

    .line 84
    goto/16 :goto_2

    .line 86
    :cond_2
    iget p1, v5, Landroid/util/TypedValue;->type:I

    .line 88
    if-ne p1, v4, :cond_3

    .line 90
    iget p1, v5, Landroid/util/TypedValue;->data:I

    .line 92
    if-nez p1, :cond_3

    .line 94
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    move-result-object p1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 101
    new-instance p2, Ljava/lang/StringBuilder;

    .line 103
    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    iget-object p3, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 108
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    invoke-virtual {v6}, Landroidx/navigation/g3;->c()Ljava/lang/String;

    .line 117
    move-result-object p3

    .line 118
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    const-string p3, ". Must be a reference to a resource."

    .line 123
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    move-result-object p2

    .line 130
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 133
    throw p1

    .line 134
    :cond_4
    iget v7, v5, Landroid/util/TypedValue;->resourceId:I

    .line 136
    if-eqz v7, :cond_6

    .line 138
    if-nez v6, :cond_5

    .line 140
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    move-result-object v1

    .line 144
    move-object v6, p3

    .line 145
    goto/16 :goto_2

    .line 147
    :cond_5
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 149
    new-instance p2, Ljava/lang/StringBuilder;

    .line 151
    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 154
    iget-object v0, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 156
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    invoke-virtual {v6}, Landroidx/navigation/g3;->c()Ljava/lang/String;

    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    const-string v0, ". You must use a \""

    .line 171
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    invoke-virtual {p3}, Landroidx/navigation/g3;->c()Ljava/lang/String;

    .line 177
    move-result-object p3

    .line 178
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    const-string p3, "\" type to reference other resources."

    .line 183
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    move-result-object p2

    .line 190
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 193
    throw p1

    .line 194
    :cond_6
    sget-object p3, Landroidx/navigation/g3;->q:Landroidx/navigation/g3;

    .line 196
    if-ne v6, p3, :cond_7

    .line 198
    sget p2, Ld3/a$b;->o:I

    .line 200
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 203
    move-result-object v1

    .line 204
    goto/16 :goto_2

    .line 206
    :cond_7
    iget p1, v5, Landroid/util/TypedValue;->type:I

    .line 208
    const/4 p3, 0x3

    .line 209
    if-eq p1, p3, :cond_e

    .line 211
    const/4 p3, 0x4

    .line 212
    if-eq p1, p3, :cond_d

    .line 214
    const/4 p3, 0x5

    .line 215
    if-eq p1, p3, :cond_c

    .line 217
    const/16 p2, 0x12

    .line 219
    if-eq p1, p2, :cond_a

    .line 221
    if-lt p1, v4, :cond_9

    .line 223
    const/16 p2, 0x1f

    .line 225
    if-gt p1, p2, :cond_9

    .line 227
    sget-object v7, Landroidx/navigation/g3;->k:Landroidx/navigation/g3;

    .line 229
    if-ne v6, v7, :cond_8

    .line 231
    sget-object v4, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 233
    const-string v9, "float"

    .line 235
    invoke-virtual/range {v4 .. v9}, Landroidx/navigation/x2$a;->a(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 238
    move-result-object v6

    .line 239
    iget p1, v5, Landroid/util/TypedValue;->data:I

    .line 241
    int-to-float p1, p1

    .line 242
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 245
    move-result-object v1

    .line 246
    goto/16 :goto_2

    .line 248
    :cond_8
    sget-object v4, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 250
    sget-object v7, Landroidx/navigation/g3;->d:Landroidx/navigation/g3;

    .line 252
    const-string v9, "integer"

    .line 254
    invoke-virtual/range {v4 .. v9}, Landroidx/navigation/x2$a;->a(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 257
    move-result-object v6

    .line 258
    iget p1, v5, Landroid/util/TypedValue;->data:I

    .line 260
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    move-result-object v1

    .line 264
    goto :goto_2

    .line 265
    :cond_9
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 267
    new-instance p2, Ljava/lang/StringBuilder;

    .line 269
    const-string p3, "unsupported argument type "

    .line 271
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    iget p3, v5, Landroid/util/TypedValue;->type:I

    .line 276
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 279
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    move-result-object p2

    .line 283
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 286
    throw p1

    .line 287
    :cond_a
    sget-object v4, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 289
    sget-object v7, Landroidx/navigation/g3;->n:Landroidx/navigation/g3;

    .line 291
    const-string v9, "boolean"

    .line 293
    invoke-virtual/range {v4 .. v9}, Landroidx/navigation/x2$a;->a(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 296
    move-result-object v6

    .line 297
    iget p1, v5, Landroid/util/TypedValue;->data:I

    .line 299
    if-eqz p1, :cond_b

    .line 301
    const/4 v2, 0x1

    .line 302
    :cond_b
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 305
    move-result-object v1

    .line 306
    goto :goto_2

    .line 307
    :cond_c
    sget-object v4, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 309
    sget-object v7, Landroidx/navigation/g3;->d:Landroidx/navigation/g3;

    .line 311
    const-string v9, "dimension"

    .line 313
    invoke-virtual/range {v4 .. v9}, Landroidx/navigation/x2$a;->a(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 316
    move-result-object v6

    .line 317
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 320
    move-result-object p1

    .line 321
    invoke-virtual {v5, p1}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 324
    move-result p1

    .line 325
    float-to-int p1, p1

    .line 326
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    move-result-object v1

    .line 330
    goto :goto_2

    .line 331
    :cond_d
    sget-object v4, Landroidx/navigation/x2;->c:Landroidx/navigation/x2$a;

    .line 333
    sget-object v7, Landroidx/navigation/g3;->k:Landroidx/navigation/g3;

    .line 335
    const-string v9, "float"

    .line 337
    invoke-virtual/range {v4 .. v9}, Landroidx/navigation/x2$a;->a(Landroid/util/TypedValue;Landroidx/navigation/g3;Landroidx/navigation/g3;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;

    .line 340
    move-result-object v6

    .line 341
    invoke-virtual {v5}, Landroid/util/TypedValue;->getFloat()F

    .line 344
    move-result p1

    .line 345
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 348
    move-result-object v1

    .line 349
    goto :goto_2

    .line 350
    :cond_e
    iget-object p1, v5, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 352
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 355
    move-result-object p1

    .line 356
    if-nez v6, :cond_f

    .line 358
    sget-object p2, Landroidx/navigation/g3;->c:Landroidx/navigation/g3$b;

    .line 360
    invoke-virtual {p2, p1}, Landroidx/navigation/g3$b;->b(Ljava/lang/String;)Landroidx/navigation/g3;

    .line 363
    move-result-object v6

    .line 364
    :cond_f
    invoke-virtual {v6, p1}, Landroidx/navigation/g3;->i(Ljava/lang/String;)Ljava/lang/Object;

    .line 367
    move-result-object v1

    .line 368
    :cond_10
    :goto_2
    if-eqz v1, :cond_11

    .line 370
    invoke-virtual {v0, v1}, Landroidx/navigation/k0$a;->b(Ljava/lang/Object;)Landroidx/navigation/k0$a;

    .line 373
    :cond_11
    if-eqz v6, :cond_12

    .line 375
    invoke-virtual {v0, v6}, Landroidx/navigation/k0$a;->d(Landroidx/navigation/g3;)Landroidx/navigation/k0$a;

    .line 378
    :cond_12
    invoke-virtual {v0}, Landroidx/navigation/k0$a;->a()Landroidx/navigation/k0;

    .line 381
    move-result-object p1

    .line 382
    return-object p1
.end method

.method private final e(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ld3/a$b;->m:[I

    .line 3
    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p3

    .line 7
    const-string v0, "obtainAttributes(...)"

    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sget v0, Ld3/a$b;->n:I

    .line 14
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-direct {p0, p3, p1, p4}, Landroidx/navigation/x2;->d(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/k0;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroidx/navigation/k0;->c()Z

    .line 27
    move-result p4

    .line 28
    if-eqz p4, :cond_0

    .line 30
    invoke-virtual {p1, v0, p2}, Landroidx/navigation/k0;->f(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 33
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 38
    return-void

    .line 39
    :cond_1
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 41
    const-string p2, "Arguments must have a name"

    .line 43
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 46
    throw p1
.end method

.method private final f(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ld3/a$b;->m:[I

    .line 3
    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p3

    .line 7
    const-string v0, "obtainAttributes(...)"

    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sget v0, Ld3/a$b;->n:I

    .line 14
    invoke-virtual {p3, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-direct {p0, p3, p1, p4}, Landroidx/navigation/x2;->d(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/k0;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p2, v0, p1}, Landroidx/navigation/a2;->c(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 27
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 35
    const-string p2, "Arguments must have a name"

    .line 37
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p1
.end method

.method private final g(Landroid/content/res/Resources;Landroidx/navigation/a2;Landroid/util/AttributeSet;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ld3/a$b;->r:[I

    .line 3
    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 6
    move-result-object p1

    .line 7
    const-string p3, "obtainAttributes(...)"

    .line 9
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sget p3, Ld3/a$b;->v:I

    .line 14
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    sget p3, Ld3/a$b;->t:I

    .line 20
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 23
    move-result-object p3

    .line 24
    sget v1, Ld3/a$b;->u:I

    .line 26
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 29
    move-result-object v7

    .line 30
    if-eqz v0, :cond_0

    .line 32
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 38
    :cond_0
    if-eqz p3, :cond_1

    .line 40
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_2

    .line 46
    :cond_1
    if-eqz v7, :cond_7

    .line 48
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_7

    .line 54
    :cond_2
    new-instance v8, Landroidx/navigation/q1$a;

    .line 56
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 59
    const-string v9, "getPackageName(...)"

    .line 61
    if-eqz v0, :cond_3

    .line 63
    iget-object v1, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 65
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    const/4 v4, 0x4

    .line 73
    const/4 v5, 0x0

    .line 74
    const-string v1, "${applicationId}"

    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v8, v0}, Landroidx/navigation/q1$a;->g(Ljava/lang/String;)Landroidx/navigation/q1$a;

    .line 84
    :cond_3
    if-eqz p3, :cond_5

    .line 86
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_4

    .line 92
    goto :goto_0

    .line 93
    :cond_4
    iget-object v0, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 95
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 98
    move-result-object v3

    .line 99
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    const/4 v5, 0x4

    .line 103
    const/4 v6, 0x0

    .line 104
    const-string v2, "${applicationId}"

    .line 106
    const/4 v4, 0x0

    .line 107
    move-object v1, p3

    .line 108
    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 111
    move-result-object p3

    .line 112
    invoke-virtual {v8, p3}, Landroidx/navigation/q1$a;->e(Ljava/lang/String;)Landroidx/navigation/q1$a;

    .line 115
    :cond_5
    :goto_0
    if-eqz v7, :cond_6

    .line 117
    iget-object p3, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 119
    invoke-virtual {p3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 122
    move-result-object v4

    .line 123
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    const/4 v6, 0x4

    .line 127
    move-object v2, v7

    .line 128
    const/4 v7, 0x0

    .line 129
    const-string v3, "${applicationId}"

    .line 131
    const/4 v5, 0x0

    .line 132
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 135
    move-result-object p3

    .line 136
    invoke-virtual {v8, p3}, Landroidx/navigation/q1$a;->f(Ljava/lang/String;)Landroidx/navigation/q1$a;

    .line 139
    :cond_6
    invoke-virtual {v8}, Landroidx/navigation/q1$a;->a()Landroidx/navigation/q1;

    .line 142
    move-result-object p3

    .line 143
    invoke-virtual {p2, p3}, Landroidx/navigation/a2;->e(Landroidx/navigation/q1;)V

    .line 146
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 151
    return-void

    .line 152
    :cond_7
    new-instance p1, Lorg/xmlpull/v1/XmlPullParserException;

    .line 154
    const-string p2, "Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType"

    .line 156
    invoke-direct {p1, p2}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 159
    throw p1
.end method


# virtual methods
.method public final b(I)Landroidx/navigation/g2;
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/n0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/x2;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getXml(...)"

    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {v1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 19
    move-result-object v2

    .line 20
    :cond_0
    :try_start_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x2

    .line 25
    if-eq v3, v4, :cond_1

    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v3, v5, :cond_0

    .line 30
    :cond_1
    if-ne v3, v4, :cond_3

    .line 32
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 35
    move-result-object v3

    .line 36
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 39
    invoke-direct {p0, v0, v1, v2, p1}, Landroidx/navigation/x2;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/a2;

    .line 42
    move-result-object v2

    .line 43
    instance-of v4, v2, Landroidx/navigation/g2;

    .line 45
    if-eqz v4, :cond_2

    .line 47
    check-cast v2, Landroidx/navigation/g2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 52
    return-object v2

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception v2

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :try_start_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    const-string v4, "Root element <"

    .line 64
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    const-string v3, "> did not inflate into a NavGraph"

    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object v2

    .line 79
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 81
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 84
    move-result-object v2

    .line 85
    invoke-direct {v3, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    throw v3

    .line 89
    :cond_3
    new-instance v2, Lorg/xmlpull/v1/XmlPullParserException;

    .line 91
    const-string v3, "No start tag found"

    .line 93
    invoke-direct {v2, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 96
    throw v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    :goto_0
    :try_start_2
    new-instance v3, Ljava/lang/RuntimeException;

    .line 99
    new-instance v4, Ljava/lang/StringBuilder;

    .line 101
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    const-string v5, "Exception inflating "

    .line 106
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    const-string p1, " line "

    .line 118
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 124
    move-result p1

    .line 125
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    move-result-object p1

    .line 132
    invoke-direct {v3, p1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 135
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    :goto_1
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V

    .line 139
    throw p1
.end method

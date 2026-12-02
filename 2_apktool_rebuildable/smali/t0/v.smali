.class public abstract Lt0/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt0/B;

.field public static final b:Ln/Q0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    new-instance v0, Lt0/C;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt0/v;->a:Lt0/B;

    goto :goto_0

    :cond_0
    new-instance v0, Lt0/B;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt0/v;->a:Lt0/B;

    :goto_0
    new-instance v0, Ln/Q0;

    const-class v1, Ljava/lang/Float;

    const-string v2, "translationAlpha"

    const/4 v3, 0x6

    invoke-direct {v0, v1, v2, v3}, Ln/Q0;-><init>(Ljava/lang/Class;Ljava/lang/String;I)V

    sput-object v0, Lt0/v;->b:Ln/Q0;

    new-instance v0, Ln/Q0;

    const-class v1, Landroid/graphics/Rect;

    const-string v2, "clipBounds"

    const/4 v3, 0x7

    invoke-direct {v0, v1, v2, v3}, Ln/Q0;-><init>(Ljava/lang/Class;Ljava/lang/String;I)V

    return-void
.end method

.method public static a(Landroid/view/View;IIII)V
    .locals 6

    sget-object v0, Lt0/v;->a:Lt0/B;

    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lt0/B;->e(Landroid/view/View;IIII)V

    return-void
.end method

.method public static b(Landroid/view/View;I)V
    .locals 1

    sget-object v0, Lt0/v;->a:Lt0/B;

    invoke-virtual {v0, p0, p1}, Lt0/B;->d(Landroid/view/View;I)V

    return-void
.end method

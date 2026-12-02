.class public final LX0/f;
.super LU0/f;
.source "SourceFile"


# instance fields
.field public final q:Landroid/graphics/RectF;


# direct methods
.method public constructor <init>(LU0/j;Landroid/graphics/RectF;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU0/f;-><init>(LU0/j;)V

    .line 2
    iput-object p2, p0, LX0/f;->q:Landroid/graphics/RectF;

    return-void
.end method

.method public constructor <init>(LX0/f;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LU0/f;-><init>(LU0/f;)V

    .line 4
    iget-object p1, p1, LX0/f;->q:Landroid/graphics/RectF;

    iput-object p1, p0, LX0/f;->q:Landroid/graphics/RectF;

    return-void
.end method


# virtual methods
.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    new-instance v0, LX0/g;

    invoke-direct {v0, p0}, LU0/g;-><init>(LU0/f;)V

    iput-object p0, v0, LX0/g;->y:LX0/f;

    invoke-virtual {v0}, LU0/g;->invalidateSelf()V

    return-object v0
.end method

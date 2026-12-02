.class public Ln/x;
.super Landroid/widget/ImageView;
.source "SourceFile"


# instance fields
.field public final b:Ll0/b;

.field public final c:LF/d;

.field public d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    invoke-static {p1}, Ln/S0;->a(Landroid/content/Context;)V

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Ln/x;->d:Z

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p0, p1}, Ln/R0;->a(Landroid/view/View;Landroid/content/Context;)V

    new-instance p1, Ll0/b;

    invoke-direct {p1, p0}, Ll0/b;-><init>(Landroid/view/View;)V

    iput-object p1, p0, Ln/x;->b:Ll0/b;

    invoke-virtual {p1, p2, p3}, Ll0/b;->k(Landroid/util/AttributeSet;I)V

    new-instance p1, LF/d;

    invoke-direct {p1, p0}, LF/d;-><init>(Landroid/widget/ImageView;)V

    iput-object p1, p0, Ln/x;->c:LF/d;

    invoke-virtual {p1, p2, p3}, LF/d;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public final drawableStateChanged()V
    .locals 1

    invoke-super {p0}, Landroid/widget/ImageView;->drawableStateChanged()V

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ll0/b;->a()V

    :cond_0
    iget-object v0, p0, Ln/x;->c:LF/d;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LF/d;->a()V

    :cond_1
    return-void
.end method

.method public getSupportBackgroundTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ll0/b;->h()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ll0/b;->i()Landroid/graphics/PorterDuff$Mode;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getSupportImageTintList()Landroid/content/res/ColorStateList;
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, Ln/x;->c:LF/d;

    if-eqz v1, :cond_0

    iget-object v1, v1, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    if-eqz v1, :cond_0

    iget-object v0, v1, LC2/h;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/res/ColorStateList;

    :cond_0
    return-object v0
.end method

.method public getSupportImageTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, Ln/x;->c:LF/d;

    if-eqz v1, :cond_0

    iget-object v1, v1, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    if-eqz v1, :cond_0

    iget-object v0, v1, LC2/h;->d:Ljava/io/Serializable;

    check-cast v0, Landroid/graphics/PorterDuff$Mode;

    :cond_0
    return-object v0
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    iget-object v0, p0, Ln/x;->c:LF/d;

    iget-object v0, v0, LF/d;->c:Ljava/lang/Object;

    check-cast v0, Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Landroid/graphics/drawable/RippleDrawable;

    if-nez v0, :cond_0

    invoke-super {p0}, Landroid/widget/ImageView;->hasOverlappingRendering()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Ln/x;->b:Ll0/b;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ll0/b;->m()V

    :cond_0
    return-void
.end method

.method public setBackgroundResource(I)V
    .locals 1

    invoke-super {p0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ll0/b;->n(I)V

    :cond_0
    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    iget-object p1, p0, Ln/x;->c:LF/d;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LF/d;->a()V

    :cond_0
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    iget-object v0, p0, Ln/x;->c:LF/d;

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    iget-boolean v1, p0, Ln/x;->d:Z

    if-nez v1, :cond_0

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getLevel()I

    move-result v1

    iput v1, v0, LF/d;->b:I

    :cond_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LF/d;->a()V

    iget-boolean p1, p0, Ln/x;->d:Z

    if-nez p1, :cond_1

    iget-object p1, v0, LF/d;->c:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iget v0, v0, LF/d;->b:I

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    :cond_1
    return-void
.end method

.method public setImageLevel(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageLevel(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Ln/x;->d:Z

    return-void
.end method

.method public setImageResource(I)V
    .locals 3

    iget-object v0, p0, Ln/x;->c:LF/d;

    if-eqz v0, :cond_2

    iget-object v1, v0, LF/d;->c:Ljava/lang/Object;

    check-cast v1, Landroid/widget/ImageView;

    if-eqz p1, :cond_1

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2, p1}, LK2/l;->d0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Ln/l0;->a(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    invoke-virtual {v0}, LF/d;->a()V

    :cond_2
    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageURI(Landroid/net/Uri;)V

    iget-object p1, p0, Ln/x;->c:LF/d;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LF/d;->a()V

    :cond_0
    return-void
.end method

.method public setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ll0/b;->s(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Ln/x;->b:Ll0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Ll0/b;->t(Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public setSupportImageTintList(Landroid/content/res/ColorStateList;)V
    .locals 2

    iget-object v0, p0, Ln/x;->c:LF/d;

    if-eqz v0, :cond_1

    iget-object v1, v0, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    if-nez v1, :cond_0

    new-instance v1, LC2/h;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LF/d;->d:Ljava/lang/Object;

    :cond_0
    iget-object v1, v0, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    iput-object p1, v1, LC2/h;->c:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v1, LC2/h;->b:Z

    invoke-virtual {v0}, LF/d;->a()V

    :cond_1
    return-void
.end method

.method public setSupportImageTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    iget-object v0, p0, Ln/x;->c:LF/d;

    if-eqz v0, :cond_1

    iget-object v1, v0, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    if-nez v1, :cond_0

    new-instance v1, LC2/h;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LF/d;->d:Ljava/lang/Object;

    :cond_0
    iget-object v1, v0, LF/d;->d:Ljava/lang/Object;

    check-cast v1, LC2/h;

    iput-object p1, v1, LC2/h;->d:Ljava/io/Serializable;

    const/4 p1, 0x1

    iput-boolean p1, v1, LC2/h;->a:Z

    invoke-virtual {v0}, LF/d;->a()V

    :cond_1
    return-void
.end method

.class public final Lm/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/y;
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public b:Landroid/content/Context;

.field public c:Landroid/view/LayoutInflater;

.field public d:Lm/m;

.field public e:Landroidx/appcompat/view/menu/ExpandedMenuView;

.field public f:Lm/x;

.field public g:Lm/h;


# direct methods
.method public constructor <init>(Landroid/content/ContextWrapper;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm/i;->b:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lm/i;->c:Landroid/view/LayoutInflater;

    return-void
.end method


# virtual methods
.method public final a(Lm/m;Z)V
    .locals 1

    iget-object v0, p0, Lm/i;->f:Lm/x;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lm/x;->a(Lm/m;Z)V

    :cond_0
    return-void
.end method

.method public final c(Lm/o;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final d(Landroid/content/Context;Lm/m;)V
    .locals 1

    iget-object v0, p0, Lm/i;->b:Landroid/content/Context;

    if-eqz v0, :cond_0

    iput-object p1, p0, Lm/i;->b:Landroid/content/Context;

    iget-object v0, p0, Lm/i;->c:Landroid/view/LayoutInflater;

    if-nez v0, :cond_0

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lm/i;->c:Landroid/view/LayoutInflater;

    :cond_0
    iput-object p2, p0, Lm/i;->d:Lm/m;

    iget-object p1, p0, Lm/i;->g:Lm/h;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lm/h;->notifyDataSetChanged()V

    :cond_1
    return-void
.end method

.method public final f()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final g(Lm/E;)Z
    .locals 6

    invoke-virtual {p1}, Lm/m;->hasVisibleItems()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    new-instance v0, Lm/n;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Lm/n;->b:Lm/E;

    new-instance v1, LE0/e;

    iget-object v2, p1, Lm/m;->a:Landroid/content/Context;

    invoke-direct {v1, v2}, LE0/e;-><init>(Landroid/content/Context;)V

    new-instance v3, Lm/i;

    iget-object v4, v1, LE0/e;->c:Ljava/lang/Object;

    check-cast v4, Lh/b;

    iget-object v5, v4, Lh/b;->a:Landroid/view/ContextThemeWrapper;

    invoke-direct {v3, v5}, Lm/i;-><init>(Landroid/content/ContextWrapper;)V

    iput-object v3, v0, Lm/n;->d:Lm/i;

    iput-object v0, v3, Lm/i;->f:Lm/x;

    invoke-virtual {p1, v3, v2}, Lm/m;->b(Lm/y;Landroid/content/Context;)V

    iget-object v2, v0, Lm/n;->d:Lm/i;

    iget-object v3, v2, Lm/i;->g:Lm/h;

    if-nez v3, :cond_1

    new-instance v3, Lm/h;

    invoke-direct {v3, v2}, Lm/h;-><init>(Lm/i;)V

    iput-object v3, v2, Lm/i;->g:Lm/h;

    :cond_1
    iget-object v2, v2, Lm/i;->g:Lm/h;

    iput-object v2, v4, Lh/b;->o:Ljava/lang/Object;

    iput-object v0, v4, Lh/b;->p:Landroid/content/DialogInterface$OnClickListener;

    iget-object v2, p1, Lm/m;->o:Landroid/view/View;

    if-eqz v2, :cond_2

    iput-object v2, v4, Lh/b;->e:Landroid/view/View;

    goto :goto_0

    :cond_2
    iget-object v2, p1, Lm/m;->n:Landroid/graphics/drawable/Drawable;

    iput-object v2, v4, Lh/b;->c:Landroid/graphics/drawable/Drawable;

    iget-object v2, p1, Lm/m;->m:Ljava/lang/CharSequence;

    iput-object v2, v4, Lh/b;->d:Ljava/lang/CharSequence;

    :goto_0
    iput-object v0, v4, Lh/b;->m:Lm/n;

    invoke-virtual {v1}, LE0/e;->a()Lh/f;

    move-result-object v1

    iput-object v1, v0, Lm/n;->c:Lh/f;

    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v1, v0, Lm/n;->c:Lh/f;

    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    const/16 v2, 0x3eb

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->type:I

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/high16 v3, 0x20000

    or-int/2addr v2, v3

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    iget-object v0, v0, Lm/n;->c:Lh/f;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    iget-object v0, p0, Lm/i;->f:Lm/x;

    if-eqz v0, :cond_3

    invoke-interface {v0, p1}, Lm/x;->b(Lm/m;)Z

    :cond_3
    const/4 p1, 0x1

    return p1
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lm/i;->g:Lm/h;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lm/h;->notifyDataSetChanged()V

    :cond_0
    return-void
.end method

.method public final i(Lm/x;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final k(Lm/o;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    iget-object p1, p0, Lm/i;->d:Lm/m;

    iget-object p2, p0, Lm/i;->g:Lm/h;

    invoke-virtual {p2, p3}, Lm/h;->b(I)Lm/o;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p0, p3}, Lm/m;->q(Landroid/view/MenuItem;Lm/y;I)Z

    return-void
.end method

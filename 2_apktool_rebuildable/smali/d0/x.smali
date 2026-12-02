.class public final Ld0/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic b:Ld0/O;

.field public final synthetic c:Ld0/y;


# direct methods
.method public constructor <init>(Ld0/y;Ld0/O;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/x;->c:Ld0/y;

    iput-object p2, p0, Ld0/x;->b:Ld0/O;

    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld0/x;->b:Ld0/O;

    invoke-virtual {p1}, Ld0/O;->k()V

    iget-object p1, p1, Ld0/O;->c:Ld0/t;

    iget-object p1, p1, Ld0/t;->F:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    iget-object v0, p0, Ld0/x;->c:Ld0/y;

    iget-object v0, v0, Ld0/y;->b:Ld0/I;

    invoke-virtual {v0}, Ld0/I;->E()LU0/e;

    move-result-object v0

    invoke-static {p1, v0}, Ld0/h;->f(Landroid/view/ViewGroup;LU0/e;)Ld0/h;

    move-result-object p1

    invoke-virtual {p1}, Ld0/h;->e()V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

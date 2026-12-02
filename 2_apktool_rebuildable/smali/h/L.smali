.class public final Lh/L;
.super LK2/d;
.source "SourceFile"


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lh/N;


# direct methods
.method public synthetic constructor <init>(Lh/N;I)V
    .locals 0

    iput p2, p0, Lh/L;->f:I

    iput-object p1, p0, Lh/L;->g:Lh/N;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, Lh/L;->g:Lh/N;

    iget v2, p0, Lh/L;->f:I

    packed-switch v2, :pswitch_data_0

    iput-object v0, v1, Lh/N;->y:Ll/j;

    iget-object v0, v1, Lh/N;->j:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    return-void

    :pswitch_0
    iget-boolean v2, v1, Lh/N;->u:Z

    if-eqz v2, :cond_0

    iget-object v2, v1, Lh/N;->m:Landroid/view/View;

    if-eqz v2, :cond_0

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/View;->setTranslationY(F)V

    iget-object v2, v1, Lh/N;->j:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {v2, v3}, Landroid/view/View;->setTranslationY(F)V

    :cond_0
    iget-object v2, v1, Lh/N;->j:Landroidx/appcompat/widget/ActionBarContainer;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/ActionBarContainer;->setVisibility(I)V

    iget-object v2, v1, Lh/N;->j:Landroidx/appcompat/widget/ActionBarContainer;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/ActionBarContainer;->setTransitioning(Z)V

    iput-object v0, v1, Lh/N;->y:Ll/j;

    iget-object v2, v1, Lh/N;->q:LE2/c;

    if-eqz v2, :cond_1

    iget-object v3, v1, Lh/N;->p:Lh/M;

    invoke-virtual {v2, v3}, LE2/c;->E(Ll/a;)V

    iput-object v0, v1, Lh/N;->p:Lh/M;

    iput-object v0, v1, Lh/N;->q:LE2/c;

    :cond_1
    iget-object v0, v1, Lh/N;->i:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    if-eqz v0, :cond_2

    sget-object v1, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-static {v0}, LP/C;->c(Landroid/view/View;)V

    :cond_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.class public final LP1/j;
.super Ll0/H;
.source "SourceFile"


# static fields
.field public static final f:LP1/f;


# instance fields
.field public final e:LH1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LP1/f;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LP1/f;-><init>(I)V

    sput-object v0, LP1/j;->f:LP1/f;

    return-void
.end method

.method public constructor <init>(LH1/c;)V
    .locals 1

    sget-object v0, LP1/j;->f:LP1/f;

    invoke-direct {p0, v0}, Ll0/H;-><init>(Ll0/c;)V

    iput-object p1, p0, LP1/j;->e:LH1/c;

    return-void
.end method


# virtual methods
.method public final c(Ll0/l0;I)V
    .locals 6

    check-cast p1, LP1/i;

    iget-object v0, p0, Ll0/H;->d:Ll0/f;

    iget-object v0, v0, Ll0/f;->f:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    const-string v0, "getItem(...)"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p2, Lcom/jarvis/assistant/data/model/ChatTurn;

    iget-object v0, p1, LP1/i;->u:LL1/h;

    iget-object v1, v0, LL1/h;->a:Ljava/lang/Object;

    check-cast v1, Landroid/widget/LinearLayout;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->getUserTranscript()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    iget-object v3, v0, LL1/h;->g:Ljava/lang/Object;

    check-cast v3, Landroid/widget/LinearLayout;

    const/16 v4, 0x8

    const/4 v5, 0x0

    if-nez v2, :cond_0

    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    iget-object v2, v0, LL1/h;->i:Ljava/lang/Object;

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->getUserTranscript()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v2, LP1/g;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v1, p2, v3}, LP1/g;-><init>(LP1/i;Landroid/content/Context;Lcom/jarvis/assistant/data/model/ChatTurn;I)V

    iget-object v3, v0, LL1/h;->e:Ljava/lang/Object;

    check-cast v3, Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v2, LP1/g;

    iget-object v3, p1, LP1/i;->v:LP1/j;

    invoke-direct {v2, v3, p2}, LP1/g;-><init>(LP1/j;Lcom/jarvis/assistant/data/model/ChatTurn;)V

    iget-object v3, v0, LL1/h;->f:Ljava/lang/Object;

    check-cast v3, Landroid/widget/ImageView;

    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    :goto_0
    invoke-virtual {p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->getJarvisResponse()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    iget-object v3, v0, LL1/h;->b:Ljava/lang/Object;

    check-cast v3, Landroid/widget/LinearLayout;

    if-nez v2, :cond_1

    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    iget-object v2, v0, LL1/h;->h:Ljava/lang/Object;

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {p2}, Lcom/jarvis/assistant/data/model/ChatTurn;->getJarvisResponse()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v2, LP1/g;

    const/4 v3, 0x1

    invoke-direct {v2, p1, v1, p2, v3}, LP1/g;-><init>(LP1/i;Landroid/content/Context;Lcom/jarvis/assistant/data/model/ChatTurn;I)V

    iget-object p1, v0, LL1/h;->c:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageView;

    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance p1, LP1/h;

    const/4 p2, 0x0

    invoke-direct {p1, p2, v1}, LP1/h;-><init>(ILjava/lang/Object;)V

    iget-object p2, v0, LL1/h;->d:Ljava/lang/Object;

    check-cast p2, Landroid/widget/ImageView;

    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method public final d(Landroid/view/ViewGroup;)Ll0/l0;
    .locals 12

    const-string v0, "parent"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c0040

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const v0, 0x7f09006a

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v4, v1

    check-cast v4, Landroid/widget/ImageView;

    if-eqz v4, :cond_0

    const v0, 0x7f09006b

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Landroid/widget/ImageView;

    if-eqz v5, :cond_0

    const v0, 0x7f090097

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroid/widget/ImageView;

    if-eqz v6, :cond_0

    const v0, 0x7f090098

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Landroid/widget/ImageView;

    if-eqz v7, :cond_0

    const v0, 0x7f090159

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_0

    const v0, 0x7f090162

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/LinearLayout;

    if-eqz v9, :cond_0

    const v0, 0x7f09029c

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/TextView;

    if-eqz v10, :cond_0

    const v0, 0x7f0902d8

    invoke-static {p1, v0}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_0

    new-instance v0, LL1/h;

    move-object v3, p1

    check-cast v3, Landroid/widget/LinearLayout;

    move-object v2, v0

    invoke-direct/range {v2 .. v11}, LL1/h;-><init>(Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;)V

    new-instance p1, LP1/i;

    invoke-direct {p1, p0, v0}, LP1/i;-><init>(LP1/j;LL1/h;)V

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Missing required view with ID: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

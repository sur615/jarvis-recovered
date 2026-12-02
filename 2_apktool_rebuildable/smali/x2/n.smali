.class public final Lx2/n;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lx2/o;

.field public d:I


# direct methods
.method public constructor <init>(Lx2/o;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/n;->c:Lx2/o;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lx2/n;->b:Ljava/lang/Object;

    iget p1, p0, Lx2/n;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lx2/n;->d:I

    iget-object p1, p0, Lx2/n;->c:Lx2/o;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lx2/o;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

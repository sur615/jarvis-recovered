.class public Ln/X;
.super Ll0/d;
.source "SourceFile"


# instance fields
.field public final synthetic d:Ln/Z;


# direct methods
.method public constructor <init>(Ln/Z;)V
    .locals 1

    iput-object p1, p0, Ln/X;->d:Ln/Z;

    const/4 v0, 0x6

    invoke-direct {p0, v0, p1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final e(I)V
    .locals 1

    iget-object v0, p0, Ln/X;->d:Ln/Z;

    invoke-static {v0, p1}, Ln/Z;->e(Ln/Z;I)V

    return-void
.end method

.method public final f(I)V
    .locals 1

    iget-object v0, p0, Ln/X;->d:Ln/Z;

    invoke-static {v0, p1}, Ln/Z;->d(Ln/Z;I)V

    return-void
.end method

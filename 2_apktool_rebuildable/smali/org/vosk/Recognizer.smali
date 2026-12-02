.class public Lorg/vosk/Recognizer;
.super Lcom/sun/jna/PointerType;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vosk/Recognizer$EndpointerMode;
    }
.end annotation


# direct methods
.method public constructor <init>(Lorg/vosk/Model;F)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lorg/vosk/LibVosk;->vosk_recognizer_new(Lorg/vosk/Model;F)Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jna/PointerType;-><init>(Lcom/sun/jna/Pointer;)V

    .line 2
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    if-eqz p1, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Failed to create a recognizer"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lorg/vosk/Model;FLjava/lang/String;)V
    .locals 0

    .line 7
    invoke-virtual {p1}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-static {p1, p2, p3}, Lorg/vosk/LibVosk;->vosk_recognizer_new_grm(Lcom/sun/jna/Pointer;FLjava/lang/String;)Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jna/PointerType;-><init>(Lcom/sun/jna/Pointer;)V

    .line 8
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    if-eqz p1, :cond_0

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Failed to create a recognizer"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lorg/vosk/Model;FLorg/vosk/SpeakerModel;)V
    .locals 0

    .line 4
    invoke-virtual {p1}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-virtual {p3}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p3

    invoke-static {p1, p2, p3}, Lorg/vosk/LibVosk;->vosk_recognizer_new_spk(Lcom/sun/jna/Pointer;FLcom/sun/jna/Pointer;)Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jna/PointerType;-><init>(Lcom/sun/jna/Pointer;)V

    .line 5
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    if-eqz p1, :cond_0

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Failed to create a recognizer"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public acceptWaveForm([BI)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lorg/vosk/LibVosk;->vosk_recognizer_accept_waveform(Lcom/sun/jna/Pointer;[BI)Z

    move-result p1

    return p1
.end method

.method public acceptWaveForm([FI)Z
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lorg/vosk/LibVosk;->vosk_recognizer_accept_waveform_f(Lcom/sun/jna/Pointer;[FI)Z

    move-result p1

    return p1
.end method

.method public acceptWaveForm([SI)Z
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lorg/vosk/LibVosk;->vosk_recognizer_accept_waveform_s(Lcom/sun/jna/Pointer;[SI)Z

    move-result p1

    return p1
.end method

.method public close()V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0}, Lorg/vosk/LibVosk;->vosk_recognizer_free(Lcom/sun/jna/Pointer;)V

    return-void
.end method

.method public getFinalResult()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0}, Lorg/vosk/LibVosk;->vosk_recognizer_final_result(Lcom/sun/jna/Pointer;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getPartialResult()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0}, Lorg/vosk/LibVosk;->vosk_recognizer_partial_result(Lcom/sun/jna/Pointer;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getResult()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0}, Lorg/vosk/LibVosk;->vosk_recognizer_result(Lcom/sun/jna/Pointer;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public reset()V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0}, Lorg/vosk/LibVosk;->vosk_recognizer_reset(Lcom/sun/jna/Pointer;)V

    return-void
.end method

.method public setEndpointerDelays(FFF)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1, p2, p3}, Lorg/vosk/LibVosk;->vosk_recognizer_set_endpointer_delays(Lcom/sun/jna/Pointer;FFF)V

    return-void
.end method

.method public setEndpointerMode(I)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_endpointer_mode(Lcom/sun/jna/Pointer;I)V

    return-void
.end method

.method public setGrammar(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_grm(Lcom/sun/jna/Pointer;Ljava/lang/String;)V

    return-void
.end method

.method public setMaxAlternatives(I)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_max_alternatives(Lcom/sun/jna/Pointer;I)V

    return-void
.end method

.method public setPartialWords(Z)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_partial_words(Lcom/sun/jna/Pointer;Z)V

    return-void
.end method

.method public setSpeakerModel(Lorg/vosk/SpeakerModel;)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-virtual {p1}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object p1

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_spk_model(Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;)V

    return-void
.end method

.method public setWords(Z)V
    .locals 1

    invoke-virtual {p0}, Lcom/sun/jna/PointerType;->getPointer()Lcom/sun/jna/Pointer;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vosk/LibVosk;->vosk_recognizer_set_words(Lcom/sun/jna/Pointer;Z)V

    return-void
.end method

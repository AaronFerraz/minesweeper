package br.com.project.cn.v2.modelo;

@FunctionalInterface
public interface CampoObserver {
    public void eventoOcorreu(Campo campo, CampoEvento evento);
}

package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.interaction.CreateStickyNoteRequestDto;
import com.couplelife.rpg.dto.interaction.StickyNoteResponseDto;
import com.couplelife.rpg.model.entity.StickyNote;
import com.couplelife.rpg.repository.StickyNoteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StickyNoteService {

    private final StickyNoteRepository stickyNoteRepository;

    public StickyNoteService(StickyNoteRepository stickyNoteRepository) {
        this.stickyNoteRepository = stickyNoteRepository;
    }

    @Transactional(readOnly = true)
    public List<StickyNoteResponseDto> getNotesByCoupleId(Long coupleId) {
        return stickyNoteRepository.findByCoupleIdOrderByCreatedAtDesc(coupleId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional
    public StickyNoteResponseDto createNote(CreateStickyNoteRequestDto dto) {
        StickyNote note = new StickyNote();
        note.setCoupleId(dto.coupleId());
        note.setAuthorId(dto.authorId());
        note.setContent(dto.content());
        note.setPosX(dto.posX() != null ? dto.posX() : 0.0);
        note.setPosY(dto.posY() != null ? dto.posY() : 0.0);

        StickyNote saved = stickyNoteRepository.save(note);
        return mapToDto(saved);
    }

    @Transactional
    public void deleteNote(Long noteId) {
        if (!stickyNoteRepository.existsById(noteId)) {
            throw new AppException("Sticky note not found: " + noteId, HttpStatus.NOT_FOUND);
        }
        stickyNoteRepository.deleteById(noteId);
    }

    public StickyNoteResponseDto mapToDto(StickyNote note) {
        return new StickyNoteResponseDto(
                note.getId(),
                note.getCoupleId(),
                note.getAuthorId(),
                note.getContent(),
                note.getPosX(),
                note.getPosY(),
                note.getCreatedAt()
        );
    }
}

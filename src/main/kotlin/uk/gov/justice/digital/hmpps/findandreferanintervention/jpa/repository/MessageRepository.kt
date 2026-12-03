package uk.gov.justice.digital.hmpps.findandreferanintervention.jpa.repository

import org.springframework.data.jpa.repository.JpaRepository
import uk.gov.justice.digital.hmpps.findandreferanintervention.jpa.entity.Message
import uk.gov.justice.digital.hmpps.findandreferanintervention.jpa.entity.Referral
import java.util.UUID

interface MessageRepository : JpaRepository<Message, UUID> {

  fun findByReferral(referral: Referral): List<Message>
}
